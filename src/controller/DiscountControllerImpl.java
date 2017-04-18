package controller;

/**
 * Implementation for DiscountController.
 */
public class DiscountControllerImpl implements DiscountController {

    /**
     * It set the discount for the tickets.
     */
    @Override
    public void setDiscount(final int nTickets, final int nUnder14, final int nStudents) {
        // costruttore della classe innestata in BookingImpl
        Discount dis = new Discount(nTickets, nUnder14, nStudents);
    }

    /**
     * It checks the discount on the tickets that they are booking.
     */
    @Override
    public boolean checkDiscount(final int nTickets, final int nUnder14, final int nStudents) {
        if (nTickets > Discount.MAX_TICKETS 
                || nUnder14 > nTickets
                || nStudents > nTickets) {
            return false;
        }
        this.setDiscount(nTickets, nUnder14, nStudents);
        return true;
    }

}
