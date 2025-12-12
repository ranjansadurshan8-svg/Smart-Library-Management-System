package K2559236_patterns.command;

import K2559236_service.K2559236ReservationService;  // Correct import for ReservationService
import K2559236_model.Reservation;  // Correct import for Reservation

/**
 * Command class to reserve a book.
 * It invokes the reserveBook method from the K2559236ReservationService.
 */
public class K2559236ReserveCommand {
    private K2559236ReservationService reservationService;
    private Reservation reservation;

    // Constructor to initialize the reservation service and the reservation
    public K2559236ReserveCommand(K2559236ReservationService reservationService, Reservation reservation) {
        this.reservationService = reservationService;
        this.reservation = reservation;
    }

    // Execute method that calls reserveBook on the service
    public void execute() {
        reservationService.reserveBook(reservation);  // Executes the reservation action
    }
}
