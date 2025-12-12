package K2559236_patterns.decorator;

import K2559236_model.Book;  // Correct import from the K2559236_model package

public abstract class K2559236BookDecorator {
    protected Book book;  // This refers to the Book class from K2559236_model

    public K2559236BookDecorator(Book book) {
        this.book = book;
    }

    // Abstract method that will be implemented by the concrete decorators
    public abstract String getDescription();
}
