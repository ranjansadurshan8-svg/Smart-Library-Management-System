package K2559236_service;

import K2559236_model.Book;
import K2559236_model.User;
import K2559236_model.BorrowRecord;
import java.time.LocalDate;
import java.util.List;
import java.util.ArrayList;

public class K2559236ReportService {

    private K2559236BookService bookService;
    private K2559236UserService userService;
    private K2559236BorrowService borrowService;

    public K2559236ReportService(K2559236BookService bookService,
                                 K2559236UserService userService,
                                 K2559236BorrowService borrowService) {
        this.bookService = bookService;
        this.userService = userService;
        this.borrowService = borrowService;
    }

    // ---------------------------
    // 1. MOST BORROWED BOOKS
    // ---------------------------
    public String[][] getMostBorrowedBooks() {
        List<Book> books = bookService.getBooks();
        
        // Fetch borrow records and filter out null values
        List<BorrowRecord> records = borrowService.getBorrowRecords();
        
        int bookCount = books.size();
        int borrowCount = records.size();

        int[] borrowFrequency = new int[bookCount];

        // Count how many times each book is borrowed
        for (int i = 0; i < borrowCount; i++) {
            for (int j = 0; j < bookCount; j++) {
                if (books.get(j) != null && books.get(j).getBookId().equals(records.get(i).getBookId())) {
                    borrowFrequency[j]++;
                }
            }
        }

        // Build result table
        String[][] result = new String[bookCount][3];
        for (int i = 0; i < bookCount; i++) {
            Book book = books.get(i);
            if (book != null) {
                result[i][0] = book.getBookId();
                result[i][1] = book.getTitle();
                result[i][2] = String.valueOf(borrowFrequency[i]);
            }
        }

        return result;
    }

    // ---------------------------
    // 2. ACTIVE BORROWERS
    // ---------------------------
    public String[][] getActiveBorrowers() {
        List<User> users = userService.getUsers();
        
        // Fetch borrow records and filter out null values
        List<BorrowRecord> records = borrowService.getBorrowRecords();

        int userCount = users.size();
        int borrowCount = records.size();

        int[] borrowCountPerUser = new int[userCount];

        // Count how many books each user has borrowed
        for (int i = 0; i < borrowCount; i++) {
            for (int j = 0; j < userCount; j++) {
                if (users.get(j) != null && users.get(j).getUserId().equals(records.get(i).getUserId())) {
                    borrowCountPerUser[j]++;
                }
            }
        }

        String[][] result = new String[userCount][3];
        for (int i = 0; i < userCount; i++) {
            if (users.get(i) != null) {
                result[i][0] = users.get(i).getUserId();
                result[i][1] = users.get(i).getName();
                result[i][2] = String.valueOf(borrowCountPerUser[i]);
            }
        }

        return result;
    }

    // ---------------------------
    // 3. OVERDUE BOOKS
    // ---------------------------
    public String[][] getOverdueBooks() {
        // Fetch borrow records and filter out null values
        List<BorrowRecord> records = borrowService.getBorrowRecords();
        int borrowCount = records.size();

        List<String[]> overdueList = new ArrayList<>();
        LocalDate today = LocalDate.now();

        // Check for overdue books
        for (int i = 0; i < borrowCount; i++) {
            BorrowRecord record = records.get(i);

            if (record == null) continue;

            boolean isOverdue = record.getReturnDate() == null && record.getDueDate().isBefore(today);

            if (isOverdue) {
                overdueList.add(new String[]{
                    record.getRecordId(),
                    record.getUserId(),
                    record.getBookId(),
                    String.valueOf(record.getDueDate()),
                    String.valueOf(today.toEpochDay() - record.getDueDate().toEpochDay())
                });
            }
        }

        // Convert the list to a 2D array
        String[][] result = new String[overdueList.size()][5];
        for (int i = 0; i < overdueList.size(); i++) {
            result[i] = overdueList.get(i);
        }

        return result;
    }
}
