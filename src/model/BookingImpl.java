package model;

/**
 * 
 * This is an implementation of {@link model.Booking}.
 * 
 */
public class BookingImpl implements Booking {


    private Boolean online;
    private int nTickets;
    private Room room;

    public BookingImpl(Boolean online, Room room, int nTickets) {
        online = this.online;
        room = this.room;
        nTickets = this.nTickets;

    }

    @Override
    public Boolean setOnline() {
        return true;
    }

    @Override
    public void setFilm() {

    }

    @Override
    public int computePrice() {
        
    }

    @Override
    public Boolean isFull() {
        return true;
    }

}
