package controller;

import utilities.CreateCinema;

/**
 * It implements CinemaBalance.
 *
 */
public final class CinemaBalance {

    private CinemaBalance() {
    }

    /**
     * @return the budget of the cinema.
     */
    public static double getTotBalance() {
        return CreateCinema.getBalance().getBudget();
    }

    /**
     * @return the gain of the cinema considering how much is earned with the tickets sold.
     */
    public static double getCinemaBoxOffice() {
        return CreateCinema.getBalance().getBoxOffice();
    }

    /**
     * @return the expense of the cinema considering the cost of the movies.
     */
    public static double getCinemaExpense() {
        return CreateCinema.getBalance().getExpense();
    }
}
