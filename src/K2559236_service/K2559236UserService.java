package K2559236_service;

import K2559236_model.User;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.io.File;

public class K2559236UserService {
    private List<User> users = new ArrayList<>();  // Using List instead of array
    private final String USER_FILE = "users.csv";

    // Constructor to load users from CSV file on startup
    public K2559236UserService() {
        loadUsersFromFile();  // Load users from the file when the service is initialized
    }

    // ADD USER
    public boolean addUser(User user) {
        // Check if the user already exists based on User ID
        for (User existingUser : users) {
            if (existingUser != null && existingUser.getUserId().equals(user.getUserId())) {
                return false;  // Return false if the user already exists
            }
        }

        // Add the user to the list if not already present
        users.add(user);
        saveUsersToFile();  // Save to CSV after adding a user
        return true;
    }

    // GET ALL USERS
    public List<User> getUsers() {
        return users;
    }

    // FIND USER BY ID
    public User findById(String userId) {
        for (User user : users) {
            if (user.getUserId().equals(userId)) {
                return user;
            }
        }
        return null;
    }

    // UPDATE USER
    public boolean updateUser(String userId, User updatedUser) {
        for (int i = 0; i < users.size(); i++) {
            if (users.get(i).getUserId().equals(userId)) {
                users.set(i, updatedUser);  // Update the user in the list
                saveUsersToFile();  // Save to CSV after updating
                return true;
            }
        }
        return false;
    }

    // DELETE USER
    public boolean deleteUser(String userId) {
        for (int i = 0; i < users.size(); i++) {
            if (users.get(i).getUserId().equals(userId)) {
                users.remove(i);  // Remove the user from the list
                saveUsersToFile();  // Save the updated list to the file
                return true;  // Return true to indicate success
            }
        }
        return false;  // Return false if user not found
    }

    // Helper function to save all users to the file after an update or deletion
    private void saveUsersToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(USER_FILE))) {
            for (User user : users) {
                writer.write(user.getUserId() + "," + user.getName() + "," + user.getEmail() + ","
                        + user.getContact() + "," + user.getMembershipType());
                writer.newLine();
            }
            System.out.println("Users saved to file.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Method to load users from CSV file on startup
    private void loadUsersFromFile() {
        File file = new File(USER_FILE);
        if (!file.exists()) {
            try {
                file.createNewFile();  // Create an empty users.csv file if it doesn't exist
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        // Clear the users list before loading data to avoid duplicates
        users.clear();

        try (BufferedReader reader = new BufferedReader(new FileReader(USER_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] fields = line.split(",");
                User user = new User(fields[0], fields[1], fields[2], fields[3], fields[4]);
                users.add(user);  // Add user to the list
            }
            System.out.println("Users loaded from file.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
