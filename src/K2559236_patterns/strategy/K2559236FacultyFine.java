package K2559236_patterns.strategy;

/**
 * Faculty fine strategy - LKR 20/day
 */
public class K2559236FacultyFine implements K2559236FineStrategy {
    private static final double FINE_PER_DAY = 20.0; // LKR 20/day

    @Override
    public double calculateFine(long overdueDays) {
        return overdueDays * FINE_PER_DAY;
    }
}
