package controller;

import model.BookingImpl;
import model.Discount;
import model.DiscountImpl;

/**
 * Implementation for DiscountController.
 */
public class DiscountControllerImpl implements DiscountController {

    // The discount on the booking.
    private Discount discount = null;

    @Override
    public Discount getDiscount() {
        return this.discount;
    }

    @Override
    public void setDiscount(final int nUnder14, final int nStudents) {
        this.discount = new DiscountImpl(nUnder14, nStudents);
    }

    @Override
    public boolean checkDiscount(final int nTickets, final int nUnder14, final int nStudents) {
        if (nTickets > BookingImpl.MAX_TICKETS 
                || nUnder14 > nTickets
                || nStudents > nTickets) {
            return false;
        }
        this.setDiscount(nUnder14, nStudents);
        return true;
    }

}
