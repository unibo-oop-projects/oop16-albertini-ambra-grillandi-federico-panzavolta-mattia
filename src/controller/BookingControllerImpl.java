package controller;

import model.Booking;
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
        CreateCinema.getCinema().getRoomList().forEach(room -> {
            // The room with the film "filmTitle" is saved in the field bookedRoom.
            if (CreateCinema.getCinema().getName(CreateCinema.getCinema().getFilmScreened(room)).equals(filmTitle)) {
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
            final Booking booking = CreateCinema.getCinema().createBooking(isOnline, nTickets, bookedRoom);
            return CreateCinema.getCinema().computePrice(booking, dis, CreateCinema.getCinema().getBalance());
        } catch (final Exception e) {
            return 0.0;
        }
    }

    @Override
    public Room getBookedRoom() {
        return bookedRoom;
    }

}
