public class Main {
    public static void main(String[] args) {
        CLI_Handler studentRecordsSystem = new CLI_Handler();
        Department csis = new Department();
        studentRecordsSystem.run(csis);
    }
}
