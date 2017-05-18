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
     * It is the file in which passwords will be saved.
     */
    public static final String FILE = "C:\\Users\\Ambra\\Desktop\\prova.txt";

    /**
     * It is the number of rooms that the cinema will contain.
     */
    private static final int N_ROOM = 4;
    private static final double TICKET_PRICE = 6.0;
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
