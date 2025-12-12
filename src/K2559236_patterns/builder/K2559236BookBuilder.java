package K2559236_patterns.builder;

import K2559236_model.Book;

public class K2559236BookBuilder {

    private String bookId;
    private String title;
    private String author;
    private String category;
    private String isbn;

    public K2559236BookBuilder setBookId(String bookId) {
        this.bookId = bookId;
        return this;
    }

    public K2559236BookBuilder setTitle(String title) {
        this.title = title;
        return this;
    }

    public K2559236BookBuilder setAuthor(String author) {
        this.author = author;
        return this;
    }

    public K2559236BookBuilder setCategory(String category) {
        this.category = category;
        return this;
    }

    public K2559236BookBuilder setIsbn(String isbn) {
        this.isbn = isbn;
        return this;
    }

    public Book build() {
        return new Book(bookId, title, author, category, isbn);
    }
}
