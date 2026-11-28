public class Main {
    public static void main(String[] args) {
        CLI_Handler studentRecordsSystem = new CLI_Handler();
        Department csis = new Department();
        try{
        studentRecordsSystem.run(csis);
        } catch (java.lang.Exception e) {
            System.err.println(e.getMessage());
            throw new RuntimeException(e);
        }
    }
}
