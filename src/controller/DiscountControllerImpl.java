package controller;

/**
 * Implementation for DiscountController.
 */
public class DiscountControllerImpl implements DiscountController {

    /**
     * It set the discount for the tickets.
     */
    @Override
    public void setDiscount(final int nTickets, final int age, final boolean isStudent) {
        // costruttore della classe innestata in BookingImpl
        Discount dis = new Discount(nTickets, age, isStudent);
    }

}
