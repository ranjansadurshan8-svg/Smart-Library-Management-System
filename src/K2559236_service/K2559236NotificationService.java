/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package K2559236_service;

/**
 *
 * @author sadu
 */
public class K2559236NotificationService {
    private String[] notifications = new String[200];
    private int count = 0;

    // ADD NOTIFICATION
    public boolean addNotification(String message) {
        if (count >= notifications.length) {
            return false; // array full
        }
        notifications[count++] = message;
        return true;
    }

    // GET ALL NOTIFICATIONS
    public String[] getNotifications() {
        return notifications;
    }

    public int getCount() {
        return count;
    }

    // CLEAR NOTIFICATIONS
    public void clearNotifications() {
        for (int i = 0; i < count; i++) {
            notifications[i] = null;
        }
        count = 0;
    }
}

