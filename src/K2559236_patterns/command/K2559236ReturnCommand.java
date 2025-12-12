package K2559236_patterns.command;

import K2559236_service.K2559236BorrowService;  // Correct import for BorrowService
import java.time.LocalDate;

/**
 * Command to return a borrowed book.
 * It invokes the returnBook method from K2559236BorrowService.
 */
public class K2559236ReturnCommand {
    private K2559236BorrowService borrowService;
    private String recordId;
    private LocalDate returnDate;

    // Constructor to initialize borrowService, recordId, and returnDate
    public K2559236ReturnCommand(K2559236BorrowService borrowService, String recordId, LocalDate returnDate) {
        this.borrowService = borrowService;
        this.recordId = recordId;
        this.returnDate = returnDate;
    }

    // Execute method to return the book
    public void execute() {
        borrowService.returnBook(recordId, returnDate);  // Executes the return action
    }
}
