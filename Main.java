import java.io.IOException;
import java.nio.file.Paths;

/**
 * Starts the student records application by restoring its state from CSV files.
 */
public class Main {
    private static final String PROGRAMME_CODE = "CS9999";
    private static final String PROGRAMME_NAME = "Demo Programme";
    private static final String MODULE_CODE = "CS9999";
    private static final String MODULE_NAME = "Demo Module";
    private static final String STUDENT_ID = "25321645";
    private static final String MODULE_FOR_GRADE = "CS4013";

    private Main() {
    }

    public static void main(String[] args) throws IOException {
        CSV_handler csvHandler = new CSV_handler();
        Department department = new Department();
        csvHandler.read(department);
        System.out.println("Data directory: " + Paths.get("data").toAbsolutePath());

        // ---------- 1) Add new Programme ----------
        if (department.findProgramme(PROGRAMME_CODE) == null) {
            department.addProgramme(new Programme(PROGRAMME_CODE, PROGRAMME_NAME));
            csvHandler.write(department); // write the data in memory to CSV files
            System.out.println("Added programme " + PROGRAMME_CODE + ".");
        } else {
            System.out.println("Programme " + PROGRAMME_CODE + " already exists.");
        }

        // ---------- 2) Add new Module ----------
        if (department.findModule(MODULE_CODE) == null) {
            department.addModule(new Module(MODULE_CODE, MODULE_NAME));
            csvHandler.write(department); // write the data in memory to CSV files
            System.out.println("Added module " + MODULE_CODE + ".");
        } else {
            System.out.println("Module " + MODULE_CODE + " already exists.");
        }

        // ---------- 3) Update Grades ----------
        Student student = department.findStudent(STUDENT_ID);
        Module module = department.findModule(MODULE_FOR_GRADE);
        if (student != null && module != null) {
            Module registered = student.getRegisteredModule(MODULE_FOR_GRADE);
            if (registered != null) {
                System.out.println("Old grade: " + registered.getGrade());
                registered.setGrade(Grade.B1); // set the new grade for the student's copy of the module
                csvHandler.update(student, module); // rewrite only results/CS4013-result.csv
                System.out.println("Updated grade for student " + STUDENT_ID + " in " + MODULE_FOR_GRADE + ".");
            } else {
                System.out.println("Student " + STUDENT_ID + " is not registered for " + MODULE_FOR_GRADE + ".");
            }
        } else {
            System.out.println("Student or module not found.");
        }
    }
}
