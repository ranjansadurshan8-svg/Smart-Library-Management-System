package K2559236_patterns.strategy;

/**
 * Guest fine strategy - LKR 100/day
 */
public class K2559236GuestFine implements K2559236FineStrategy {
    private static final double FINE_PER_DAY = 100.0; // LKR 100/day

    @Override
    public double calculateFine(long overdueDays) {
        return overdueDays * FINE_PER_DAY;
    }
}
