import java.io.IOException;

/**
 * Starts the Student Records System.
 */
public class Main {
    public static void main(String[] args) throws IOException {
        Department department = new Department();

        CSV_handler csvHandler = new CSV_handler();
        csvHandler.read(department);

        UserInterface ui = new CLI_Handler();
        ui.run(department);

        csvHandler.write(department);
    }
}