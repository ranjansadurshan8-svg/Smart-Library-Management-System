// File: K2559236_patterns/observer/Subject.java
package K2559236_patterns.observer;

public interface K2559236Subject {
    void addObserver(K2559236Observer observer);  // Add an observer
    void removeObserver(K2559236Observer observer);  // Remove an observer
    void notifyObservers(String message);  // Notify all observers
}
