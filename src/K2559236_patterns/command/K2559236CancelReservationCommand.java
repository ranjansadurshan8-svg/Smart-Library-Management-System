package K2559236_patterns.command;

import K2559236_service.K2559236ReservationService;  // Correct import for ReservationService
import K2559236_model.Reservation;  // Import Reservation class

/**
 * Command to cancel a reservation
 * It uses the ReservationService to cancel a reservation based on the reservationId
 */
public class K2559236CancelReservationCommand {
    private K2559236ReservationService reservationService;
    private String reservationId;

    // Constructor to initialize the reservation service and the reservation ID
    public K2559236CancelReservationCommand(K2559236ReservationService reservationService, String reservationId) {
        this.reservationService = reservationService;
        this.reservationId = reservationId;
    }

    // Execute method to cancel the reservation
    public void execute() {
        reservationService.cancelReservation(reservationId);  // Executes the cancel action using the service
    }
}
