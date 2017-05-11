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

    // The room in which they want to book the film.
    private Room bookedRoom;

    @Override
    public int searchRoom(final String filmTitle) throws IllegalArgumentException {
        List<Room> roomList = CreateCinema.getCinema().getRoomList();
        roomList.forEach(room -> {
            // The room with the film "filmTitle" is saved in the field bookedRoom.
            if (room.getFilm().getName().equals(filmTitle)) {
                this.bookedRoom = room;
            }
        });
        if (this.bookedRoom.equals(null)) {
            throw new IllegalArgumentException();
        }
        return roomList.indexOf(bookedRoom);
    }

    @Override
    public double setBooking(final boolean isOnline, final int nTickets, final int nUnder14, final int nStudents) {
        // Creation of the discount for this booking.
        Discount dis = new DiscountControllerImpl().setDiscount(nTickets, nUnder14, nStudents);
        // Creation of the booking.
        Booking booking = new BookingImpl(isOnline, this.bookedRoom, nTickets);
        return booking.computePrice(dis);
    }

    @Override
    public Room getBookedRoom() {
        return this.bookedRoom;
    }

}
