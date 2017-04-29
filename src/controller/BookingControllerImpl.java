package controller;

import java.util.ArrayList;
import java.util.List;

import model.Cinema;
import model.Room;

/**
 * It implements BookingController.
 * 
 */
public class BookingControllerImpl implements BookingController {

    // Al posto di cinema passerò direttamente quello creato nella classe utility.
    @Override
    public Room searchRoom(final String filmTitle, final Cinema cinema) throws IllegalArgumentException {
        List<Room> roomList = cinema.getRoomList();
        roomList.forEach(room -> {
            if (room.getFilm().getName().equals(filmTitle)) {
                return room;
            }
        });
        throw new IllegalArgumentException();
    }

    @Override
    public double setBooking(final boolean isOnline, final Room room, final int nTickets, final Discount dis) {
        Booking booking = new BookingImpl(isOnline, room, nTickets);
        return booking.computePrice(dis);
    }

}
