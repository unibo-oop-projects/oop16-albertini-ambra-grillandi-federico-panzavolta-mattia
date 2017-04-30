package controller;

import model.Cinema;
import model.Room;

/**
 * It is the interface used to book seats in the cinema.
 *
 */
public interface BookingController {

    /**
     * @param filmTitle the title of the movie that he wants to book.
     * @throws IllegalArgumentException if the movie isn't screened in a room.
     */
    void searchRoom(String filmTitle) throws IllegalArgumentException;

    /**
     * 
     * @param isOnline is true if the booking is done by the client,
     *        false if it is done by the owner.
     * @param nTickets the number of tickets booked.
     * @param dis the discount that can be done on this booking according to the number of tickets,
     *        of students and under 14.
     * @return the total price of the booking.
     */
    double setBooking(boolean isOnline, int nTickets, Discount dis);
}
