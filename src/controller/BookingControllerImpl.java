package controller;

import java.util.ArrayList;
import java.util.List;

import model.Booking;
import model.BookingImpl;
import model.Cinema;
import model.Room;
import model.RoomImpl;
import utilities.CreateCinema;

/**
 * It implements BookingController.
 * 
 */
public class BookingControllerImpl implements BookingController {

    private Room bookedRoom = new RoomImpl();

    @Override
    public void searchRoom(final String filmTitle) throws IllegalArgumentException {
        List<Room> roomList = CreateCinema.getCinema().getRoomList();
        roomList.forEach(room -> {
            if (room.getFilm()/*.getName()*/.equals(filmTitle)) {
                this.bookedRoom = room;
            }
        });
        throw new IllegalArgumentException();
    }

    @Override
    public double setBooking(final boolean isOnline, final int nTickets, final int nUnder14, final int nStudents) {
        Discount dis = new DiscountControllerImpl().setDiscount(nTickets, nUnder14, nStudents);
        Booking booking = new BookingImpl(isOnline, this.bookedRoom, nTickets);
        return booking.computePrice(dis);
    }

}
