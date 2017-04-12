package controller;

/**
 * It is the interface used to book seats in the cinema.
 *
 */
public interface BookingController {

    /**
     * 
     * @param isOnline is true if the booking is done by the client,
     *        false if it is done by the owner.
     * @param balance the balance of the cinema.
     */
    void setBooking(boolean isOnline, Balance balance);
}
