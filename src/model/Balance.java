package model;

import utilities.Genre;

/**
 * This interface allows the calculation of the budget of the multiplex.
 * 
 */
public interface Balance {

    /**
     * Return the budget of the multiplex.
     * 
     * @return the budget of the multiplex
     */
    double getBudget();

    /**
     * Return the total box office.
     * 
     * @return the money earned with the sell of the tickets
     */
    double getBoxOffice();

    /**
     * Return the cost to buy a film.
     * 
     * @return the cost to buy a film
     */
    double getExpense();

    /**
     * Calculate the box office.
     * 
     * @param nTickets
     *        the number of the tickets bought
     */
    void incBoxOffice(int nTickets);

    /**
     * Calculate the cost of the film.
     * 
     * @param g
     *         the genre of the film
     */
    void incExpense(Genre g);

    /**
     * Calculate the total budget of the multiplex.
     * 
     * @param expense
     *          the price to buy the film
     */
    void computeBudget(double expense);

}
