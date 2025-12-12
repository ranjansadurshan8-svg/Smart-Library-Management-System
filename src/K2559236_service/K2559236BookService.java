package K2559236_service;

import K2559236_model.Book;
import java.util.ArrayList;
import java.util.List;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.BufferedWriter;
import java.io.IOException;

public class K2559236BookService {
    private List<Book> books = new ArrayList<>();  // Use ArrayList for dynamic resizing

    public K2559236BookService() {
        loadBooksFromFile();  // Load books from the file when the service is initialized
    }

    // ADD BOOK
    public boolean addBook(Book book) {
        books.add(book);  
        System.out.println("Book added: " + book.getBookId());
        saveBooksToFile();  
        return true;
    }

    // GET ALL BOOKS
    public List<Book> getBooks() {
        return books;  // Return the List of books
    }

    // FIND BOOK BY ID
    public Book findById(String bookId) {
        for (Book book : books) {
            if (book.getBookId().equals(bookId)) {
                return book;
            }
        }
        return null;
    }

    // UPDATE BOOK
    public boolean updateBook(String bookId, Book newBook) {
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getBookId().equals(bookId)) {
                books.set(i, newBook);  // Replace the book at index i
                saveBooksToFile();  // Save to CSV after updating
                return true;
            }
        }
        return false;
    }

    // DELETE BOOK
    public boolean deleteBook(String bookId) {
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getBookId().equals(bookId)) {
                books.remove(i);  // Remove the book from the list
                saveBooksToFile();  // Save to CSV after deleting
                return true;
            }
        }
        return false;
    }

    // Method to save books to CSV
    private void saveBooksToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("books.csv"))) {
            for (Book book : books) {
                writer.write(book.getBookId() + "," + book.getTitle() + "," + book.getAuthor() + ","
                        + book.getCategory() + "," + book.getIsbn());
                writer.newLine();
                System.out.println("Saved book: " + book.getBookId());  // Debugging line
            }
            System.out.println("Books saved to file.");
        } catch (IOException e) {
            System.out.println("Error while saving books to file: " + e.getMessage());
        }
    }

    // Method to load books from CSV file
    private void loadBooksFromFile() {
        try (BufferedReader reader = new BufferedReader(new FileReader("books.csv"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length == 5) {
                    String bookId = data[0];
                    String title = data[1];
                    String author = data[2];
                    String category = data[3];
                    String isbn = data[4];
                    Book book = new Book(bookId, title, author, category, isbn);
                    books.add(book);  // Add the book to the list
                    System.out.println("Loaded book: " + bookId);  // Debugging line
                }
            }
            System.out.println("Books loaded from file.");
        } catch (IOException e) {
            System.out.println("Error while loading books from file: " + e.getMessage());
        }
    }

    // Convert List<Book> to Book[] if needed (when you need to return the data in an array format)
    public Book[] getBooksArray() {
        return books.toArray(new Book[0]);  // Convert List to Array
    }
}
