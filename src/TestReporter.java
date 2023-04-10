public class TestReporter {

    private static final String RESET  = "\u001B[0m";
    private static final String GREEN  = "\u001B[32m";
    private static final String RED    = "\u001B[31m";
    private static final String YELLOW = "\u001B[33m";
    private static final String BOLD   = "\u001B[1m";
    private static final String CYAN   = "\u001B[36m";

    public static void printResults(TestResult result) {
        System.out.println();
        System.out.println(BOLD + "═══════════════════════════ TEST RESULTS ═══════════════════════════" + RESET);
        System.out.println();

        String currentClass = "";
        for (TestResult.Entry entry : result.getEntries()) {
            if (!entry.className().equals(currentClass)) {
                currentClass = entry.className();
                System.out.println(BOLD + CYAN + "  " + currentClass + RESET);
            }

            String icon;
            String color;
            switch (entry.status()) {
                case PASSED  -> { icon = "✓"; color = GREEN; }
                case FAILED  -> { icon = "✗"; color = RED; }
                case SKIPPED -> { icon = "○"; color = YELLOW; }
                case ERROR   -> { icon = "!"; color = RED; }
                default      -> { icon = "?"; color = RESET; }
            }

            String name = entry.displayName() != null ? entry.displayName() : entry.testName();
            System.out.printf("    %s%s %s%s (%dms)%n", color, icon, name, RESET, entry.durationMs());

            if (entry.message() != null && !entry.message().isEmpty()) {
                System.out.printf("      %s%s%s%n", color, entry.message(), RESET);
            }
        }

        System.out.println();
        System.out.println(BOLD + "───────────────────────────────────────────────────────────────────" + RESET);

        String passedStr  = GREEN  + result.passed()  + " passed" + RESET;
        String failedStr  = result.failed() > 0 ? RED + result.failed() + " failed" + RESET : result.failed() + " failed";
        String skippedStr = result.skipped() > 0 ? YELLOW + result.skipped() + " skipped" + RESET : result.skipped() + " skipped";
        String errorsStr  = result.errors() > 0 ? RED + result.errors() + " errors" + RESET : result.errors() + " errors";

        System.out.printf("  Tests: %s, %s, %s, %s | Total: %d | Time: %dms%n",
            passedStr, failedStr, skippedStr, errorsStr,
            result.total(), result.getTotalDurationMs());

        if (result.allPassed()) {
            System.out.println("  " + GREEN + BOLD + "All tests passed!" + RESET);
        } else {
            System.out.println("  " + RED + BOLD + "Some tests failed." + RESET);
        }

        System.out.println(BOLD + "═══════════════════════════════════════════════════════════════════" + RESET);
        System.out.println();
    }
}
