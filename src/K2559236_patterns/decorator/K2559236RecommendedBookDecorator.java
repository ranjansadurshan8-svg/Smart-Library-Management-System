package K2559236_patterns.decorator;

import K2559236_model.Book;  // Correct import for the Book class from model package

// Decorator for adding a "Recommended" tag to the book description
public class K2559236RecommendedBookDecorator extends K2559236BookDecorator {

    // Constructor for RecommendedBookDecorator
    public K2559236RecommendedBookDecorator(Book book) {
        super(book);  // Pass the Book object to the base class constructor
    }

    @Override
    public String getDescription() {
        return book.getDescription() + " - Recommended";  // Adds "Recommended" to the description
    }
}
