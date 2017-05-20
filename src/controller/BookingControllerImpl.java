package controller;

import java.util.List;

import model.Booking;
import model.BookingImpl;
import model.Discount;
import model.Room;
import utilities.CreateCinema;

/**
 * It implements BookingController.
 *
 */
public class BookingControllerImpl implements BookingController {

    // The room in which they want to book the film.
    private Room bookedRoom = null;

    @Override
    public void searchRoom(final String filmTitle) throws IllegalArgumentException {
        final List<Room> roomList = CreateCinema.getCinema().getRoomList();
        roomList.forEach(room -> {
            // The room with the film "filmTitle" is saved in the field bookedRoom.
            if (room.getFilm().getName().equals(filmTitle)) {
                bookedRoom = room;
            }
        });
        if (bookedRoom == null) {
            throw new IllegalArgumentException();
        }
    }

    @Override
    public double setBooking(final boolean isOnline, final int nTickets, final Discount dis) {
        // Creation of the booking.
        try {
            final Booking booking = new BookingImpl(isOnline, nTickets, bookedRoom);
            return booking.computePrice(dis, CreateCinema.getBalance());
        } catch (final Exception e) {
            return 0.0;
        }
    }

    @Override
    public Room getBookedRoom() {
        return bookedRoom;
    }

}
