package utilities;

import model.Balance;
import model.BalanceImpl;
import model.Cinema;
import model.CinemaImpl;
import model.Owner;
import model.OwnerImpl;

/**
 * It is the static class that creates the cinema and its owner and balance.
 *
 */
public final class CreateCinema {

    /**
     * It is the number of rooms that the cinema will contain.
     */
    private static final int N_ROOM = 4;
    private static final int TICKET_PRICE = 6; // meglio double
    private static Cinema multiplexCinema = new CinemaImpl(N_ROOM);
    private static Owner owner = new OwnerImpl();
    private static Balance balance = new BalanceImpl(TICKET_PRICE);

    private CreateCinema() {
    }

    /**
     * @return the cinema.
     */
    public static Cinema getCinema() {
        return multiplexCinema;
    }

    /**
     * @return the owner of the cinema.
     */
    public static Owner getOwner() {
        return owner;
    }

    /**
     * @return the balance of the cinema.
     */
    public static Balance getBalance() {
        return balance;
    }
}
