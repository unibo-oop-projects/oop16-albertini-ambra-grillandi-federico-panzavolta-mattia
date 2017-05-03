package model;

public class BookingImpl implements Booking {

    private Boolean online;
    private int nTickets;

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
        return 0;
    }

    @Override
    public Boolean isFull() {
        return null;
    }

}
