package controller;

import model.Room;

/**
 * It implements BookingController.
 * 
 */
public class BookingControllerImpl implements BookingController {

    @Override
    public double setBooking(final boolean isOnline, final Room room, final int nTickets, final Discount dis) {
        Booking booking = new BookingImpl(isOnline, room, nTickets);
        return booking.computePrice(dis);
    }

}
