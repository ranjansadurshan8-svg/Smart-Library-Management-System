package K2559236_patterns.state;

import K2559236_model.Book;  // Import the Book class

public class K2559236AvailableState implements K2559236BookState {

    @Override
    public void updateAvailability(Book book) {
        // Update the book's availability status to "Available"
        book.setAvailabilityStatus("Available");
    }
}
