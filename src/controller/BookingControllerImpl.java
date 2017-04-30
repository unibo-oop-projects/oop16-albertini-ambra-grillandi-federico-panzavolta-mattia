package controller;

import java.util.ArrayList;
import java.util.List;

import model.Booking;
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
    public double setBooking(final boolean isOnline, final int nTickets, final Discount dis) {
        Booking booking = new BookingImpl(isOnline, this.BookedRoom, nTickets);
        return booking.computePrice(dis);
    }

}
