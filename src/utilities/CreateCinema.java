package utilities;

import model.Balance;
import model.BalanceImpl;
import model.Cinema;
import model.CinemaImpl;

/**
 * It is the static class that creates the cinema and its owner and balance.
 *
 */
public final class CreateCinema {

    private static Cinema multiplexCinema = new CinemaImpl();
    private static Owner owner = new OwnerImpl();
    private static Balance balance = new BalanceImpl();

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
