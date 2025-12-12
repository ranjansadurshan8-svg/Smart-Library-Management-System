package K2559236_patterns.decorator;

import K2559236_model.Book;  // Correct import from the model package

// Decorator for adding a "Special Edition" tag to the book description
public class K2559236SpecialEditionBookDecorator extends K2559236BookDecorator {

    public K2559236SpecialEditionBookDecorator(Book book) {
        super(book); // Calling the parent constructor
    }

    @Override
    public String getDescription() {
        return book.getDescription() + " - Special Edition";  // Appends "Special Edition" to the description
    }
}
