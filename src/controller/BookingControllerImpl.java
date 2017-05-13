package controller;

import java.util.ArrayList;
import java.util.List;

import model.Booking;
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
    public double setBooking(final boolean isOnline, final Discount dis) {
        // Creation of the booking.
        Booking booking = new BookingImpl(isOnline, this.bookedRoom, dis.getNTickets());
        return booking.computePrice(dis);
    }

    @Override
    public Room getBookedRoom() {
        return this.bookedRoom;
    }

}
