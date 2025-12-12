package K2559236_patterns.command;

import K2559236_service.K2559236BorrowService;  // Correct import for BorrowService
import K2559236_model.BorrowRecord;  // Import for BorrowRecord

/**
 * Command class to borrow a book.
 * It calls the borrowBook method from the K2559236BorrowService.
 */
public class K2559236BorrowCommand {
    private K2559236BorrowService borrowService;
    private BorrowRecord borrowRecord;

    // Constructor
    public K2559236BorrowCommand(K2559236BorrowService borrowService, BorrowRecord borrowRecord) {
        this.borrowService = borrowService;
        this.borrowRecord = borrowRecord;
    }

    // Execute method that calls borrowBook on the service
    public void execute() {
        borrowService.borrowBook(borrowRecord);  // Executes the borrow action
    }
}
