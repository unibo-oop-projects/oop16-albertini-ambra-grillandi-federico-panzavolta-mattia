package controller;

/**
 * This is the Controller interface.
 *
 */
public interface Controller {

    //These methods use methods of BookingController.
    /**
     * It searches the room using searchRoom() from BookingController.
     * @param filmTitle the title of the movie that he wants to book.
     * @throws IllegalArgumentException if the movie isn't screened in a room.
     * @return the index of required room.
     */
    int searchRoom(String filmTitle) throws IllegalArgumentException;

    /**
     * It sets the booking calling setBooking() from BookingController.
     * @param isOnline is true if the booking is done by the client,
     *        false if it is done by the owner.
     * @param nTickets the number of tickets booked.
     * @param nUnder14 the number of people who are less than 14 years old.
     * @param nStudents the number of students that want to buy a ticket.
     * @return the price of the booking.
     */
    double booking(boolean isOnline, int nTickets, int nUnder14, int nStudents);

}
