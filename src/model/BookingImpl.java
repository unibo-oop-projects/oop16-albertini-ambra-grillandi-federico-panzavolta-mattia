package model;

public class BookingImpl implements Booking{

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
