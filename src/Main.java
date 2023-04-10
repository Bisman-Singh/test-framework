public class Main {
    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║     Mini Test Framework              ║");
        System.out.println("╚══════════════════════════════════════╝");
        System.out.println();

        TestRunner runner = new TestRunner();
        TestResult result = runner.runAll(SampleTests.class);
        TestReporter.printResults(result);

        System.exit(result.allPassed() ? 0 : 1);
    }
}
