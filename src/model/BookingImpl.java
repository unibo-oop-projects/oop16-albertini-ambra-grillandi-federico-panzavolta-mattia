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
    private Film film;
    private int seatsLeft;
    private double priceDiscounted;

    /**
     * Builds a new {@link BookingImpl}.
     * 
     * @param online
     *           true if you want to buy the tickets online
     * @param room
     *           the room where the film is screened
     * @param nTickets
     *           the number of tickets you want to buy
     */
    public BookingImpl(final Boolean online, final Room room, final int nTickets) {
        this.online = online;
        this.room = room;
        if (nTickets <= room.getSeats()) {
        	this.nTickets = nTickets;
        }
        


    }

    @Override
    public Boolean setOnline() {
        return true;
    }

    @Override
    public void setFilm(final Film film) {
        this.film = film;
    }

    @Override
    public double computePrice(Discount dis) {
    	this.priceDiscounted = dis.nUnder14 * Discount.UNDER14_DISCOUNT + dis.nStudents * Discount.STUDENT_DISCOUNT;
        return this.priceDiscounted;
    }

    @Override
    public Boolean isFull() {
    	if (this.seatsLeft - nTickets <= 0) {
    		return true;
    	}
    	else {
    		return false;
    	}
    }
    
    public static class Discount {
    	
    	private static final double STUDENT_DISCOUNT = 2.5;
        private static final double UNDER14_DISCOUNT = 3;

    	private int nStudents;
    	private int nUnder14;
    	private int nTickets;
    	
    	public Discount (int nTickets, int nUnder14, int nStudents) {
    		this.nTickets = nTickets;
    		this.nUnder14 = nUnder14;
    		this.nStudents = nStudents;
    	}
    }
}
