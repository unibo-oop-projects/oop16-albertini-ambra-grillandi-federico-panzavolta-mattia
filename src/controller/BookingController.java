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
     */
    void setBooking(boolean isOnline);
}
