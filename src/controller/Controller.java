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

    //These methods use methods of CinemaBalance.
    /**
     * It returns the total balance of the cinema using getTotBalance() of CinemaBalance.
     * @return the total balance of the cinema.
     */
    double totBalance();

    /**
     * It returns the box office of the cinema using getCinemaBoxOffice() of CinemaBalance.
     * @return the box office of the cinema.
     */
    double cinemaBoxOffice();

    /**
     * It returns the expense of the cinema using getCinemaExpense() of CinemaBalance.
     * @return the expense of the cinema.
     */
    double cinemaExpense();

    // This one uses methods of DiscountController.
    /**
     * It checks the discount on the booking using checkDiscount() of DiscountController.
     * @param nTickets the number of the tickets that he/she wants to book.
     * @param nUnder14 the number of the people who want to go to the cinema that are under 14.
     * @param nStudents the number of students who want to go to the cinema.
     * @return false if the number of tickets are more than the max of tickets that can be booked,
     *               if the number of people under 14 are more than the number of tickets,
     *               if the students are more than the ticket that they are booking.
     */
    boolean checkDiscount(int nTickets, int nUnder14, int nStudents);

    // These methods use methods of FilmController.

}
