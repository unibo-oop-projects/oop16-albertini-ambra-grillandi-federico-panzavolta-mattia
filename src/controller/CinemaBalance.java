package controller;

/**
 * It is the interface used to get the balance to the GUI.
 *
 */
public interface CinemaBalance {

    /**
     * @return the budget of the cinema.
     */
    double getTotBalance();

    /**
     * @return the gain of the cinema considering how much is earned with the tickets sold.
     */
    double getCinemaBoxOffice();

    /**
     * @return the expense of the cinema considering the cost of the movies.
     */
    double getCinemaExpense();
}
