package K2559236_service;

import K2559236_model.BorrowRecord;
import K2559236_model.User;
import K2559236_patterns.strategy.K2559236FineStrategy;
import K2559236_patterns.strategy.K2559236FacultyFine;
import K2559236_patterns.strategy.K2559236GuestFine;
import K2559236_patterns.strategy.K2559236StudentFine;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class K2559236BorrowService {
    private List<BorrowRecord> borrowRecords = new ArrayList<>();
    private final String BORROW_RECORD_FILE = "borrowRecords.csv";  // CSV file to store borrow records

    // Reference to userService for checking user details
    private K2559236UserService userService;  

    // List of observers for book return notifications
    private List<K2559236ReservationObserver> reservationObservers = new ArrayList<>();

    // Constructor: Load borrow records from file
    public K2559236BorrowService(K2559236UserService userService) {
        this.userService = userService;
        loadBorrowRecordsFromFile();  // Load borrow records from file when the service starts
        System.out.println("BorrowService initialized. Records loaded: " + borrowRecords.size());
    }

    // Add a ReservationObserver
    public void addReservationObserver(K2559236ReservationObserver observer) {
        reservationObservers.add(observer);
    }

    // Notify all observers when a book is returned
    private void notifyObservers(String bookId) {
        for (K2559236ReservationObserver observer : reservationObservers) {
            observer.bookReturned(bookId);  // Notify observers (ReservationService)
        }
    }

    // Add Borrow Record
    public boolean borrowBook(BorrowRecord record) {
        borrowRecords.add(record);
        saveBorrowRecordsToFile();  // Save the records to the file after adding
        return true;
    }

    // Return Book and Notify Observers
    public boolean returnBook(String recordId, LocalDate returnDate) {
    for (BorrowRecord record : borrowRecords) {
        if (record.getRecordId().equals(recordId)) {
            record.setReturnDate(returnDate);
            record.setStatus("Returned");
            
            // Check if the return date is after the due date (overdue)
            if (returnDate.isAfter(record.getDueDate())) {
                long overdueDays = returnDate.toEpochDay() - record.getDueDate().toEpochDay();
                String overdueMessage = "Book ID: " + record.getBookId() + " is overdue by " + overdueDays + " days. Please return it as soon as possible.";
                
            }
            
            saveBorrowRecordsToFile();

            // Notify observers (reservation service) when a book is returned
            notifyObservers(record.getBookId());
            return true;
        }
    }
    return false;
}
    
 

    // Calculate the due date based on user's membership type
    public LocalDate calculateDueDate(User user) {
        LocalDate borrowDate = LocalDate.now();

        // Different due dates based on membership type
        switch (user.getMembershipType()) {
            case "Student":
                return borrowDate.plusDays(14);  // Students have 14 days to borrow
            case "Faculty":
                return borrowDate.plusDays(30);  // Faculty have 30 days to borrow
            case "Guest":
                return borrowDate.plusDays(7);   // Guests have 7 days to borrow
            default:
                return borrowDate;  // Default, no due date if type is invalid
        }
    }

    // Calculate fine for overdue books based on user's membership type
    public double calculateFine(User user, LocalDate returnDate, LocalDate dueDate) {
        if (returnDate.isBefore(dueDate) || returnDate.isEqual(dueDate)) {
            return 0.0;  // No fine if returned on time
        }

        long overdueDays = returnDate.toEpochDay() - dueDate.toEpochDay();  // Calculate overdue days
        K2559236FineStrategy fineStrategy = getFineStrategy(user);

        return fineStrategy.calculateFine(overdueDays);  // Calculate fine based on strategy
    }
    
public boolean deleteBorrowRecord(String recordId) {
    // Find the record by ID and remove it
    for (BorrowRecord record : borrowRecords) {
        if (record.getRecordId().equals(recordId)) {
            borrowRecords.remove(record);
            saveBorrowRecordsToFile();  // Save the updated list to the file
            return true;  // Successfully deleted
        }
    }
    return false;  // Record not found
}

    // Get the appropriate fine strategy based on membership type
    private K2559236FineStrategy getFineStrategy(User user) {
        switch (user.getMembershipType()) {
            case "Student":
                return new K2559236StudentFine();
            case "Faculty":
                return new K2559236FacultyFine();
            case "Guest":
                return new K2559236GuestFine();
            default:
                return new K2559236StudentFine();  // Default to student fine if type is invalid
        }
    }

    // Check Borrowing Limit
    public boolean checkBorrowLimit(String userId) {
    User user = userService.findById(userId);  // Get user by ID

    if (user == null) {  // Handle the case where the user is not found
        System.out.println("Error: User not found.");
        return false;  // Or handle appropriately
    }

    int borrowLimit = 0;

    // Define borrowing limits based on user type
    switch (user.getMembershipType()) {
        case "Student":
            borrowLimit = 5;  // Students can borrow up to 5 books
            break;
        case "Faculty":
            borrowLimit = 10; // Faculty can borrow up to 10 books
            break;
        case "Guest":
            borrowLimit = 3;  // Guests can borrow up to 3 books
            break;
        default:
            return false;  // Invalid membership type
    }

    // Count the number of books the user has borrowed
    long borrowedBooks = borrowRecords.stream()
            .filter(record -> record.getUserId().equals(userId) && record.getStatus().equals("Borrowed"))
            .count();

    return borrowedBooks < borrowLimit;
}
// Add this method to K2559236BorrowService
public boolean isBookOverdue(String bookId) {
    // Find the active borrow record for the book
    BorrowRecord record = findActiveBorrowByBook(bookId);
    
    if (record != null) {
        LocalDate dueDate = record.getDueDate();
        LocalDate currentDate = LocalDate.now();

        // Check if the current date is after the due date
        return currentDate.isAfter(dueDate);
    }
    return false;  // No active borrow record, so not overdue
}


    // Save Borrow Records to a file
    private void saveBorrowRecordsToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(BORROW_RECORD_FILE))) {
            for (BorrowRecord record : borrowRecords) {
                writer.write(record.getRecordId() + "," + record.getUserId() + "," + record.getBookId() + ","
                        + record.getBorrowDate() + "," + record.getDueDate() + ","
                        + (record.getReturnDate() != null ? record.getReturnDate() : "") + "," + record.getStatus());
                writer.newLine();
            }
            System.out.println("Borrow records saved to file.");  // Log message to confirm writing
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Load Borrow Records from a file
    private void loadBorrowRecordsFromFile() {
        File file = new File(BORROW_RECORD_FILE);
        if (!file.exists()) {
            try {
                file.createNewFile();  // Create an empty file if it doesn't exist
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(BORROW_RECORD_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] fields = line.split(",");
                String recordId = fields[0];
                String userId = fields[1];
                String bookId = fields[2];
                LocalDate borrowDate = LocalDate.parse(fields[3]);
                LocalDate dueDate = LocalDate.parse(fields[4]);
                LocalDate returnDate = fields[5].isEmpty() ? null : LocalDate.parse(fields[5]);
                String status = fields[6];

                BorrowRecord record = new BorrowRecord(recordId, userId, bookId, borrowDate, dueDate);
                if (returnDate != null) {
                    record.setReturnDate(returnDate);
                }
                record.setStatus(status);
                borrowRecords.add(record);  // Add the loaded record to the list
            }
            System.out.println("Borrow records loaded from file: " + borrowRecords.size() + " records.");  // Log to check loaded data
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Get all Borrow Records
    public List<BorrowRecord> getBorrowRecords() {
        return borrowRecords;
    }

    // Find Borrow Record by Record ID
    public BorrowRecord findByRecordId(String recordId) {
        for (BorrowRecord record : borrowRecords) {
            if (record.getRecordId().equals(recordId)) {
                return record;
            }
        }
        return null;
    }

    // Find Active Borrow by Book
    public BorrowRecord findActiveBorrowByBook(String bookId) {
        for (BorrowRecord record : borrowRecords) {
            if (record.getBookId().equals(bookId) && record.getStatus().equals("Borrowed")) {
                return record;
            }
        }
        return null;
    }

    // Get count of borrow records
    public int getCount() {
        return borrowRecords.size();
    }
}
