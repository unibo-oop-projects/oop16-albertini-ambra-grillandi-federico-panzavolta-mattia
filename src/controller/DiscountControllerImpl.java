package controller;

import model.Discount;
import model.ModelImpl;
import utilities.CreateCinema;

/**
 * Implementation for DiscountController.
 */
public class DiscountControllerImpl implements DiscountController {

    // The discount on the booking.
    private Discount discount = null;

    @Override
    public Discount getDiscount() {
        return discount;
    }

    @Override
    public void setDiscount(final int nUnder14, final int nStudents) {
        discount = CreateCinema.getCinema().createDiscount(nUnder14, nStudents);
    }

    @Override
    public boolean checkDiscount(final int nTickets, final int nUnder14, final int nStudents) {
        if (nTickets > ModelImpl.MAX_TICKETS || nUnder14 + nStudents > nTickets) {
            return false;
        }
        setDiscount(nUnder14, nStudents);
        return true;
    }

}
