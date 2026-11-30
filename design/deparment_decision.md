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