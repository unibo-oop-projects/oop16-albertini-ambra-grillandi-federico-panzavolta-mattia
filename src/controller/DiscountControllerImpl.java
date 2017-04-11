package controller;

/**
 * Implementation for DiscountController.
 */
public class DiscountControllerImpl implements DiscountController {

    /**
     * It set the discount for the tickets.
     */
    @Override
    public void setDiscount(final int nTickets, final int nUnder14, final int nStudent) {
        // costruttore della classe innestata in BookingImpl
        Discount dis = new Discount(nTickets, nUnder14, nStudents);
    }

    /**
     * It checks the discount on the tickets that they are booking.
     */
    @Override
    public boolean checkDiscount(final Discount discount) {
        if (discount.getNTickets() > Discount.MAX_TICKETS 
                || discount.getNUnder14() > discount.getNTickets()
                || discount.getNStudents > discount.getNTickets()) {
            return false;
        }
        return true;
    }

}
