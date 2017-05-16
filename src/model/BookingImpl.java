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
        if (nTickets >= room.getSeats()) {
            final String msg = "The number of ticket is more than the number of seats";
            throw new IllegalArgumentException(msg);
        }
        this.nTickets = nTickets;
        this.seatsLeft = room.getSeats();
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
    public void computePrice(final Discount dis, final Balance b) {
        final double totalPriceDiscounted = dis.nUnder14 * Discount.UNDER14_DISCOUNT + dis.nStudents * Discount.STUDENT_DISCOUNT;
        final double totalStandardPrice = dis.nTickets * b.getTicketCost();
        final double totalPrice = totalPriceDiscounted + totalStandardPrice;
        b.computeBudget(totalPrice);
    }

    @Override
    public Boolean isFull() {
        return this.seatsLeft <= 0;
    }

    public final class Discount {

        private static final double STUDENT_DISCOUNT = 2.5;
        private static final double UNDER14_DISCOUNT = 3;

        private final int nStudents;
        private final int nUnder14;
        private final int nTickets;

        public Discount(final int nTickets, final int nUnder14, final int nStudents) {
            this.nTickets = nTickets;
            this.nUnder14 = nUnder14;
            this.nStudents = nStudents;
        }
    }
}
