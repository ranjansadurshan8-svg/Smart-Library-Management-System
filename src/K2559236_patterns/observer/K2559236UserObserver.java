/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package K2559236_patterns.observer;

/**
 *
 * @author sadu
 */
// Correct constructor for K2559236UserObserver
public class K2559236UserObserver {
    private String userId;

    // Constructor
    public K2559236UserObserver(String userId) {
        this.userId = userId;
    }

    // Observer update method
    public void update(String message) {
        System.out.println("User " + userId + " received notification: " + message);
    }
}
