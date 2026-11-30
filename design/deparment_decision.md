Yes—if **Department is your application/business-logic layer**, the flow should be:

```text
Main → UserInterface → Department → Storable → CSV_handler
                            ↕
                     Student, Faculty,
                     Programme, Module
```

`Main` wires dependencies and starts the application. The UI collects input and displays results. It asks `Department` to perform each use case. `Department` coordinates the domain objects and persistence; it shouldn’t make the UI or domain entities responsible for storage.

For that design, inject `Storable` into `Department`. Then load the data before starting the UI:

```java
public static void main(String[] args) {
    Storable storage = new CSV_handler();
    Department department = new Department(storage);

    try {
        storage.read(department);

        UserInterface ui = new CLI_handler();
        ui.run(department);
    } catch (IOException e) {
        System.err.println("Could not load or save records: " + e.getMessage());
    }
}
```

That constructor is a **proposed change**: `Department` currently has no `Storable` dependency. The current `Main` creates a storage object but doesn’t use it.

For changes initiated by the user, the flow should be:

```text
CLI_handler → department.addStudent(...)
CLI_handler → department.registerStudent(...)
CLI_handler → department.recordGrade(...)
```

`Department` then validates and coordinates changes to `Student`, `Faculty`, and other domain objects, and calls `storage.write(this)` or a targeted operation such as `storage.update(...)` as appropriate.

In particular, the CLI currently calls `faculty.setResult(...)`, and `Faculty` holds a `Storable`. To match your intended design, route grade recording through `Department` instead—e.g. `department.recordGrade(faculty, student, grade)`—and remove the persistence dependency from `Faculty`. That gives each layer one clear role while keeping `Main` as the place that assembles the application.
---
# Refactoring plan
---
The boundary should be: **`Department` owns the domain state and checks; `Storable` defines persistence operations; `CSV_handler` only reads and writes CSV files.** `Main` can create the storage implementation and pass it into the application, but should not call `CSV_handler` methods.

### 1. Change the `Storable` contract

In `Storable.java`, change loading to return the loaded state instead of receiving a department to mutate:

```java
Department read() throws IOException;
void write(Department department) throws IOException;
void update(Student student, Module module) throws IOException;
```

The `Department` argument remains necessary for `write`: the stateless handler needs to know which department’s data to persist. `update` can remain limited to the student and module because `Department` will check membership before delegating.

### 2. Make `CSV_handler` stateless with respect to the department

In `CSV_handler.java`:

- Remove its `Department department` field and all assignments to it.
- Change `read(Department)` to create and populate a temporary `Department`, then return it. Keep the existing load order and validation.
- Keep `write(Department)` parameterized, but remove any state assignment at the end.
- In `update(Student, Module)`, remove checks that rely on the remembered department. Keep checks concerning the file operation itself, such as a usable module code and valid result CSV rows.
- When loading faculty, stop passing the handler into `Faculty`; the handler should not become part of a faculty object’s domain behavior.

The `dataDirectory` field is fine to keep: it configures where CSV files are stored, rather than retaining a department.

### 3. Make `Department` coordinate persistence and enforce domain rules

In `Department.java`:

- Give each department a `Storable` dependency, supplied through its constructor.
- Add a load operation that requires the department to be empty, calls `storable.read()`, then transfers the loaded state into itself.
- Add a save operation that calls `storable.write(this)`.
- Add a grade-persistence operation that checks the student and module belong to this department **by object identity**, checks the student is registered for the module and has a grade, then calls `storable.update(student, module)`.

This preserves the current membership guarantees without making the CSV handler retain a department.

### 4. Route grading through `Department`

This requires updating `Faculty.java` and `CLI_handler.java` as well:

- Remove `Storable` from `Faculty` and stop having `Faculty.setResult` persist directly.
- Move the grading operation to `Department`—for example, `department.setResult(faculty, student, grade)`. It should verify faculty and student membership, the faculty member’s assigned module, and the student’s registration before recording the grade and requesting persistence.
- Have the CLI call the department operation instead of calling `Faculty.setResult` for a persistence side effect.

That keeps both the domain checks and the action that triggers persistence behind the `Department` boundary.

### 5. Wire dependencies at startup

In `Main.java`, construct a `Storable` implementation and inject it into the department. Main may instantiate `CSV_handler` as the implementation, but it should not call `read`, `write`, or `update` on it. It then hands the department to the `UserInterface` implementation.

### 6. Verify behavior and update documentation

Update affected constructors, call sites, and Javadocs, then run the project’s existing compile/tests. Tests should verify:

- CSV reads populate a department while malformed files still fail without partially loading it.
- Saving writes the same supported files and relationships.
- A department rejects foreign students, modules, or faculty before persistence is called.
- The CSV handler can be reused with different departments and retains no department reference.
- Faculty grading still updates the in-memory grade and persists the corresponding result row.

One naming note: the current interface is `UserInterface` (not `UserInterfase`).