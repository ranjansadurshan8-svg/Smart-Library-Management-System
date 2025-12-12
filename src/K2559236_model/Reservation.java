package K2559236_model;

import java.time.LocalDate;

public class Reservation {
    private String reservationId;
    private String userId;
    private String bookId;
    private LocalDate reservationDate;
    private String status; // "Active", "Canceled", "Ready"

    public Reservation(String reservationId, String userId, String bookId, LocalDate reservationDate) {
        this.reservationId = reservationId;
        this.userId = userId;
        this.bookId = bookId;
        this.reservationDate = reservationDate;
        this.status = "Active";
    }

    // GETTERS and SETTERS
    public String getReservationId() { return reservationId; }
    public String getUserId() { return userId; }
    public String getBookId() { return bookId; }
    public LocalDate getReservationDate() { return reservationDate; }
    public String getStatus() { return status; }

    public void setStatus(String status) { this.status = status; }
}
