import java.util.ArrayList;
import java.util.List;

public class TestResult {

    public enum Status { PASSED, FAILED, SKIPPED, ERROR }

    public record Entry(String className, String testName, String displayName,
                        Status status, long durationMs, String message) {
    }

    private final List<Entry> entries = new ArrayList<>();
    private long totalDurationMs;

    public void addEntry(String className, String testName, String displayName,
                         Status status, long durationMs, String message) {
        entries.add(new Entry(className, testName, displayName, status, durationMs, message));
    }

    public List<Entry> getEntries() { return entries; }

    public long passed()  { return entries.stream().filter(e -> e.status() == Status.PASSED).count(); }
    public long failed()  { return entries.stream().filter(e -> e.status() == Status.FAILED).count(); }
    public long skipped() { return entries.stream().filter(e -> e.status() == Status.SKIPPED).count(); }
    public long errors()  { return entries.stream().filter(e -> e.status() == Status.ERROR).count(); }
    public int total()    { return entries.size(); }

    public long getTotalDurationMs() { return totalDurationMs; }
    public void setTotalDurationMs(long ms) { this.totalDurationMs = ms; }

    public boolean allPassed() { return failed() == 0 && errors() == 0; }
}
