/**
 * Starts the student records application by restoring its state from CSV files.
 */
public class Main {
   public static void main(String[] args) {
        Storable store = new CSV_handler();
        UserInterface studentRecordsSystem = new CLI_handler();
        Department csis = new Department(store);
        try{
        studentRecordsSystem.run(csis);
        } catch (java.lang.Exception e) {
            System.err.println(e.getMessage());
        }
    }
}
