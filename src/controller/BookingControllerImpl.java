package controller;

import java.util.ArrayList;
import java.util.List;

import model.Booking;
import model.BookingImpl;
import model.BookingImpl.Discount;
import model.Cinema;
import model.Room;
import model.RoomImpl;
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
        List<Room> roomList = CreateCinema.getCinema().getRoomList();
        roomList.forEach(room -> {
            // The room with the film "filmTitle" is saved in the field bookedRoom.
            if (room.getFilm().getName().equals(filmTitle)) {
                this.bookedRoom = room;
            }
        });
        if (this.bookedRoom == null) {
            throw new IllegalArgumentException();
        }
    }

    @Override
    public double setBooking(final boolean isOnline, final int nTickets, final Discount dis) {
        // Creation of the booking.
        try {
            Booking booking = new BookingImpl(isOnline, nTickets, this.bookedRoom);
            return booking.computePrice(dis);
        } catch (Exception e) {
            return 0.0;
        }
    }

    @Override
    public Room getBookedRoom() {
        return this.bookedRoom;
    }

}
