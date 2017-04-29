package controller;

import model.Balance;

/**
 * It is the interface used to get the balance to the GUI.
 *
 */
public interface CinemaBalance {

    /**
     * @param balance the balance of the cinema.
     * @return the budget of the cinema.
     */
    double getTotBalance(Balance balance);

    /**
     * 
     * @param balance of the cinema.
     * @return the gain of the cinema considering how much is earned with the tickets saled.
     */
    double getCinemaGain(Balance balance);

    /**
     * @param balance of the cinema.
     * @return the expense of the cinema considering the cost of the movies.
     */
    double getCinemaExpense(Balance balance);
}
