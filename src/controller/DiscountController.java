package controller;

import model.BookingImpl.Discount;

/**
 * It is the interface used to set the discount.
 * 
 */
public interface DiscountController {

    /**
     * It returns the computed discount.
     * @return the discount
     */
    Discount getDiscount();

    /**
     * It sets the discount for the tickets.
     * @param nTickets the number of the tickets that he/she wants to book.
     * @param nUnder14 the number of the people who want to go to the cinema that are under 14.
     * @param nStudents the number of students who want to go to the cinema.
     */
    void setDiscount(int nTickets, int nUnder14, int nStudents);

    /**
     * It is used to check the discount for the booking.
     * @param nTickets the number of the tickets that he/she wants to book.
     * @param nUnder14 the number of the people who want to go to the cinema that are under 14.
     * @param nStudents the number of students who want to go to the cinema.
     * @return false if the number of tickets are more than the max of tickets that can be booked,
     *               if the number of people under 14 are more than the number of tickets,
     *               if the students are more than the ticket that they are booking.
     */
    boolean checkDiscount(int nTickets, int nUnder14, int nStudents);
}
