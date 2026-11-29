public class Main {
    public static void main(String[] args) {
        Storable dataHandler = new CSV_handler();
        UserInterface studentRecordsSystem = new CLI_Handler();
        Department csis = new Department();
        try{
        studentRecordsSystem.run(csis);
        } catch (java.lang.Exception e) {
            System.err.println(e.getMessage());
        }
    }
}
