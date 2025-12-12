package K2559236_patterns.state;

import K2559236_model.Book;  // Import Book class

// The Book State interface that every state will implement
public interface K2559236BookState {
    void updateAvailability(Book book);  // Abstract method to update availability

}


