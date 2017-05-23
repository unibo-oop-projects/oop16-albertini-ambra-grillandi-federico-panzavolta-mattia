package model;

/**
 * 
 * This is an implementation of {@link model.Booking}.
 * 
 */
public class BookingImpl implements Booking {

    private static final double STUDENT_DISCOUNT = 2.5;
    private static final double UNDER14_DISCOUNT = 3;
    private static final int MAX_TICKETS = 20;

    private Boolean online;
    private final int nTickets;
    private Room room;
    private Film film;
    private int seatsLeft;
    private int firstConstructorCall = 0;

    /**
     * Builds a new {@link BookingImpl}.
     * 
     * @param online
     *           true if you want to buy the tickets online
     * @param room
     *           the room where the film is screened
     *
     */
    public BookingImpl(final Boolean online, final int nTickets, final Room room) {
        if (firstConstructorCall == 0) {
            seatsLeft = room.getSeats();
            firstConstructorCall++;
        }
        this.online = online;
        if (nTickets > MAX_TICKETS) {
            final String msg = "The number of ticket is more than the number of seats";
            throw new IllegalArgumentException(msg);
        } else {
            if (isFull()) {
                final String msg = "The number of ticket is more than the number of seats";
                throw new IllegalArgumentException(msg);
           }
        }
        this.nTickets = nTickets;
        seatsLeft -= this.nTickets;
    }

    @Override
    public void setRoom(final Room room) {
        this.room = room;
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
    public double computePrice(final Discount discount, final Balance balance) {
        final double totalPriceDiscounted = discount.getNumberUnder14() * UNDER14_DISCOUNT + discount.getNumberStudents() * STUDENT_DISCOUNT;
        final double totalStandardPrice = (this.nTickets - (discount.getNumberUnder14() + discount.getNumberStudents())) * balance.getTicketCost();
        final double totalPrice = totalPriceDiscounted + totalStandardPrice;
        balance.incBoxOffice(totalPrice);
        return totalPrice;
    }

    private Boolean isFull() {
        return (seatsLeft <= 0 || seatsLeft - this.nTickets < 0);
    }
}
