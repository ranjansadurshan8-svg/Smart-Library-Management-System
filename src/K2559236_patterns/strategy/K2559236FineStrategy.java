package K2559236_patterns.strategy;

// FineStrategy interface defines the contract for calculating fines
public interface K2559236FineStrategy {
    double calculateFine(long overdueDays);
}
