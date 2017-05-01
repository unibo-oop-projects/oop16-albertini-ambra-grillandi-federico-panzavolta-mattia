package controller;

/**
 * Implementation for DiscountController.
 */
public class DiscountControllerImpl implements DiscountController {

    private Discount discount;

    @Override
    public Discount getDiscount() {
        return this.discount;
    }

    /**
     * It set the discount for the tickets.
     */
    @Override
    public void setDiscount(final int nTickets, final int nUnder14, final int nStudents) {
        // costruttore della classe innestata in BookingImpl
        this.discount = new Discount(nTickets, nUnder14, nStudents);
        /*return new BookingControllerImpl().setBooking(isOnline, nTickets, dis);*/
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
