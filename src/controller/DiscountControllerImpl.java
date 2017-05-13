package controller;

import model.BookingImpl;
import model.BookingImpl.Discount;

/**
 * Implementation for DiscountController.
 */
public class DiscountControllerImpl implements DiscountController {

    // The discount on the booking.
    private Discount discount = null;

    /**
     * This is the getter of the field discount.
     * @return the field discount.
     */
    public Discount getDiscount() {
        return this.discount;
    }

    @Override
    public void setDiscount(final int nTickets, final int nUnder14, final int nStudents) {
        // costruttore della classe innestata in BookingImpl
        this.discount = new Discount(nTickets, nUnder14, nStudents);
        /*return new BookingControllerImpl().setBooking(isOnline, nTickets, dis);*/
    }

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
