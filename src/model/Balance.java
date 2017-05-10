package model;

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
    int getBudget();

    /**
     * Return the total box office.
     * 
     * @return the money earned with the sell of the tickets
     */
    int getBoxOffice();

    /**
     * Return the cost to buy a film.
     * 
     * @return the cost to buy a film
     */
    int getExpense();

    /**
     * Calculate the box office.
     * 
     * @return the calculated the box office
     */
    void incBoxOffice(int nTickets);

    /**
     * Calculate the cost of the film.
     * 
     * @return the calculated cost of the film.
     */
    int incExpense(Film film);

    /**
     * Calculate the total budget of the multiplex.
     * 
     * @return the budget after the calculation.
     */
    int computeBudget();

}
