package controller;

/**
 * It is the interface used to set the discount.
 * 
 */
public interface DiscountController {
    /**
     * It set the discount for the tickets.
     * @param nTickets the number of the tickets that he/she wants to book.
     * @param age the age of the people that want to go to the cinema.
     * @param isStudent if he/she is a student.
     */
    void setDiscount(int nTickets, int age, boolean isStudent);
}
