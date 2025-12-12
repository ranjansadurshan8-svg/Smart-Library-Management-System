package K2559236_patterns.decorator;

import K2559236_model.Book;  // Import Book class

public class K2559236FeaturedBookDecorator extends K2559236BookDecorator {

    public K2559236FeaturedBookDecorator(Book book) {
        super(book);  // Call the superclass constructor to initialize the book
    }

    @Override
    public String getDescription() {
        return book.getDescription() + " - Featured";  // Use the getDescription() method from Book
    }
}
