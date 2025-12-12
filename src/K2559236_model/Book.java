package K2559236_model;

public class Book {
    private String bookId;
    private String title;
    private String author;
    private String category;
    private String isbn;
    private String availabilityStatus;  // Added field for book availability status

    public Book(String bookId, String title, String author, String category, String isbn) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.category = category;
        this.isbn = isbn;
        this.availabilityStatus = "Available";  // Default value for availability
    }

    // Getters and Setters for all fields

    public String getBookId() { return bookId; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getCategory() { return category; }
    public String getIsbn() { return isbn; }

    // Setters for book fields
    public void setTitle(String title) { this.title = title; }
    public void setAuthor(String author) { this.author = author; }
    public void setCategory(String category) { this.category = category; }
    public void setIsbn(String isbn) { this.isbn = isbn; }

    // Getter and Setter for availabilityStatus
    public String getAvailabilityStatus() { return availabilityStatus; }
    public void setAvailabilityStatus(String availabilityStatus) {
        this.availabilityStatus = availabilityStatus;
    }

    // Method to get the book description (for use in decorators)
    public String getDescription() {
    return "Title: " + title + ", Author: " + author + ", Category: " + category +
           ", ISBN: " + isbn + ", Availability: " + availabilityStatus;
}

}
