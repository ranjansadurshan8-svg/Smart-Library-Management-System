package K2559236_service;

import K2559236_model.Reservation;
import K2559236_ui.K2559236ReservationPanel;  // Add this import

import java.io.*;
import java.time.LocalDate;

public class K2559236ReservationService implements K2559236ReservationObserver {

    private Reservation[] reservations = new Reservation[200];
    private int count = 0;
    private final String RESERVATION_FILE = "reservations.csv";  // File to store reservations
    private K2559236ReservationPanel reservationPanel;  // Store reference to reservation panel
    
    
    // Constructor: Load reservations from file
    public K2559236ReservationService() {
         this.reservationPanel = reservationPanel;  // Store the reference
        loadReservationsFromFile();  // Load reservations from the file when the service starts
    }
    public void setReservationPanel(K2559236ReservationPanel reservationPanel) {
        this.reservationPanel = reservationPanel; // Set the reference to the panel
    }
     // Inside bookReturned method, use this reference to update the UI
     @Override
    public void bookReturned(String bookId) {
        // Find all reservations for the returned book
        Reservation[] reservations = findReservationsByBook(bookId);

        // Change the status of active reservations to "Ready"
        for (Reservation reservation : reservations) {
            if (reservation != null && reservation.getStatus().equals("Active")) {
                reservation.setStatus("Ready");
                // Notify the user about availability
                System.out.println("Reservation for book " + bookId + " is now ready for pickup.");
            }
        }

        // Save updated reservations to the file
        saveReservationsToFile();
    }
    


    // Method to refresh the reservation table (update UI)
    private void refreshReservationTable() {
        // This method can be used to trigger UI updates in the main application (e.g., update JTable)
        System.out.println("Refreshing reservation table.");
    }

    // Save reservations to a file
    private void saveReservationsToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(RESERVATION_FILE))) {
            for (int i = 0; i < count; i++) {
                Reservation reservation = reservations[i];
                writer.write(reservation.getReservationId() + "," +
                        reservation.getUserId() + "," +
                        reservation.getBookId() + "," +
                        reservation.getReservationDate() + "," +
                        reservation.getStatus());
                writer.newLine();
            }
            System.out.println("Reservations saved to file.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Load reservations from a file
    private void loadReservationsFromFile() {
        File file = new File(RESERVATION_FILE);
        if (!file.exists()) {
            return;  // If the file doesn't exist, no data to load
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(RESERVATION_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] fields = line.split(",");
                String reservationId = fields[0];
                String userId = fields[1];
                String bookId = fields[2];
                LocalDate reservationDate = LocalDate.parse(fields[3]);
                String status = fields[4];

                Reservation reservation = new Reservation(reservationId, userId, bookId, reservationDate);
                reservation.setStatus(status);
                reservations[count++] = reservation;  // Add the loaded reservation to the array
            }
            System.out.println("Reservations loaded from file.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // ADD RESERVATION
    public boolean reserveBook(Reservation reservation) {
        if (count >= reservations.length) {
            return false; // array full
        }
        reservations[count++] = reservation;
        saveReservationsToFile();  // Save data to file after adding reservation
        return true;
    }

    // CANCEL RESERVATION
    public boolean cancelReservation(String reservationId) {
        for (int i = 0; i < count; i++) {
            if (reservations[i].getReservationId().equals(reservationId)) {
                reservations[i].setStatus("Canceled");
                saveReservationsToFile();  // Save data to file after canceling
                return true;
            }
        }
        return false;
    }

    // FIND RESERVATION BY ID
    public Reservation findByReservationId(String reservationId) {
        for (int i = 0; i < count; i++) {
            if (reservations[i].getReservationId().equals(reservationId)) {
                return reservations[i];
            }
        }
        return null;
    }
public boolean deleteReservation(String reservationId) {
    for (int i = 0; i < count; i++) {
        if (reservations[i].getReservationId().equals(reservationId)) {
            // Shift the array elements to remove the reservation
            for (int j = i; j < count - 1; j++) {
                reservations[j] = reservations[j + 1]; // Shift the array elements to the left
            }
            reservations[count - 1] = null; // Nullify the last element
            count--; // Decrease the count of reservations
            saveReservationsToFile(); // Save the updated reservations to the file
            return true; // Successfully deleted the reservation
        }
    }
    return false; // Reservation not found
}

    // FIND RESERVATIONS FOR A BOOK (used for notifications)
    public Reservation[] findReservationsByBook(String bookId) {
        Reservation[] result = new Reservation[count];
        int index = 0;

        for (int i = 0; i < count; i++) {
            if (reservations[i].getBookId().equals(bookId) 
                && reservations[i].getStatus().equals("Active")) {
                result[index++] = reservations[i];
            }
        }
        return result;
    }

    // GET ALL RESERVATIONS
    public Reservation[] getReservations() {
        return reservations;
    }

    public int getCount() {
        return count;
    }
}
