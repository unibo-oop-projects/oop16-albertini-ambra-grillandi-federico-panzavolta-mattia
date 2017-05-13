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
     * @return the calculated the box office
     */
    void incBoxOffice(int nTickets);

    /**
     * Calculate the cost of the film.
     * 
     * @return the calculated cost of the film.
     */
    double incExpense(Film film);

    /**
     * Calculate the total budget of the multiplex.
     * 
     * @return the budget after the calculation.
     */
    double computeBudget();

}
