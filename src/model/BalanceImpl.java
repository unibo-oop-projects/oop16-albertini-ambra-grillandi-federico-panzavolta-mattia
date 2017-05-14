package model;

import utilities.Genre;

/**
 * 
 * This is an implementation of {@link model.Balance}.
 * 
 */
public class BalanceImpl implements Balance {

    private static final int INITIAL_BUDGET = 10000;

    private double totalBudget;
    private double boxOffice;
    private double expense;
    private final double ticketCost;

    /**
     * Builds a new {@link FilmImpl}.
     * 
     * @param ticketCost
     *             the price of the ticket
     * 
     */
    public BalanceImpl(final int ticketCost) {
        this.ticketCost = ticketCost;
        this.totalBudget = INITIAL_BUDGET;
    }

    @Override
    public double getBudget() {
        return this.totalBudget;
    }

    @Override
    public double getBoxOffice() {
        return this.boxOffice;
    }

    @Override
    public double getExpense() {
        return this.expense;
    }

    @Override
    public void incBoxOffice(final int nTickets) {
        this.boxOffice = this.boxOffice + nTickets * this.ticketCost;
    }

    @Override
    public void incExpense(final Genre g) {
        this.expense = g.getPrice();
        computeBudget(this.expense);
    }

    @Override
    public void computeBudget(final double expense) {
        if (this.totalBudget > expense) {
            this.totalBudget = this.totalBudget - expense;
        }
    }

}
