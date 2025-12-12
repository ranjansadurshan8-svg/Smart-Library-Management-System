package K2559236_patterns.observer;

import java.util.ArrayList;
import java.util.List;

public class K2559236NotificationSubject implements K2559236Subject {
    private List<K2559236Observer> observers = new ArrayList<>();  // List to store observers

    // Add an observer to the list
    @Override
    public void addObserver(K2559236Observer observer) {
        observers.add(observer);
    }

    // Remove an observer from the list
    @Override
    public void removeObserver(K2559236Observer observer) {
        observers.remove(observer);
    }

    // Notify all observers with a message
    @Override
    public void notifyObservers(String message) {
        for (K2559236Observer observer : observers) {
            observer.update(message);  // Calling update method of each observer
        }
    }
}
