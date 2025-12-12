package K2559236_patterns.strategy;

/**
 * Student fine strategy - LKR 50/day
 */
public class K2559236StudentFine implements K2559236FineStrategy {
    private static final double FINE_PER_DAY = 50.0; // LKR 50/day

    @Override
    public double calculateFine(long overdueDays) {
        return overdueDays * FINE_PER_DAY;
    }
}
