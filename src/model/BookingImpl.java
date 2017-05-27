package model;

/**
 * 
 * This is an implementation of {@link model.Booking}.
 * 
 */
public class BookingImpl implements Booking {

    private static final double STUDENT_DISCOUNT = 1 / 10;
    private static final double UNDER14_DISCOUNT = 1 / 5;
    private static final double ONLINE_PRIZE_INCREMENT = 6 / 5;
    private static final int MAX_TICKETS = 20;

    private final Boolean online;
    private final int nTickets;
    private Room room;
    private Film film;

    /**
     * Builds a new {@link BookingImpl}.
     * 
     * @param online
     *           true if you want to buy the tickets online
     * @param nTickets
     *           the number of tickets to buy
     * @param room
     *           the room where the film is screened
     * 
     */
    public BookingImpl(final Boolean online, final int nTickets, final Room room) throws IllegalArgumentException {
        if (room.isFull()) {
            final String msg = "You can't book any more tickets";
            throw new IllegalArgumentException(msg);
        }
        this.nTickets = nTickets;
        if (this.nTickets > MAX_TICKETS) {
            final String msg = "The number of ticket is more than the number of seats";
            throw new IllegalArgumentException(msg);
        }
        if (room.getSeatsLeftToBook() - this.nTickets < 0) {
            final String msg = "The number of tickets is more than the number of seats";
            throw new IllegalArgumentException(msg);
        }
        if (room.getSeatsLeftToBook() - nTickets == 0) {
            room.setSeatsStatus(true);
        }
        room.setSeatsLeftToBook(nTickets);
        this.online = online;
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
        if (this.nTickets < discount.getNumberUnder14() + discount.getNumberStudents()) {
            final String msg = "The discounted tickets are more than the booked tickets";
            throw new IllegalArgumentException(msg);
        }
        final double totalPriceDiscounted;
        final double totalStandardPrice;
        final double totalPrice;
        final double priceIncremented;
        if (this.online) {
            priceIncremented = balance.getTicketCost() + balance.getTicketCost() * ONLINE_PRIZE_INCREMENT;
            totalPriceDiscounted = discount.getNumberUnder14() * (priceIncremented - (priceIncremented * UNDER14_DISCOUNT))
                                   + discount.getNumberStudents() * (priceIncremented - (priceIncremented * STUDENT_DISCOUNT));
            totalStandardPrice = (this.nTickets - (discount.getNumberUnder14() + discount.getNumberStudents())) * priceIncremented;
        } else {
            totalPriceDiscounted = discount.getNumberUnder14() * (balance.getTicketCost() - (balance.getTicketCost() 
                                   * UNDER14_DISCOUNT)) + discount.getNumberStudents() * (balance.getTicketCost()
                                   - (balance.getTicketCost() * STUDENT_DISCOUNT));
            totalStandardPrice = (this.nTickets - (discount.getNumberUnder14() + discount.getNumberStudents()))
                                 * balance.getTicketCost();
        }
        totalPrice = totalPriceDiscounted + totalStandardPrice;
        balance.incBoxOffice(totalPrice);
        return totalPrice;
    }
}
