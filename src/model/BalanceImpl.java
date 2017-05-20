package model;

import utilities.Genre;

/**
 * 
 * This is an implementation of {@link model.Balance}.
 * 
 */
public class BalanceImpl implements Balance {

    private static final double INITIAL_BUDGET = 10000;

    private double totalBudget;
    private double boxOffice;
    private double expense;
    private final double ticketCost;

    /**
     * Builds a new {@link BalanceImpl}.
     * 
     * @param ticketCost
     *             the price of the ticket
     * 
     */
    public BalanceImpl(final double ticketCost) {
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
    public double getTicketCost() {
        return this.ticketCost;
    }

    @Override
    public void incBoxOffice(final double money) {
        this.totalBudget += money;
    }

    @Override
    public void incExpense(final Genre g) {
        this.expense = g.getPrice();
        computeBudget(this.expense);
    }

    @Override
    public void computeBudget(final double expense) {
        if (this.totalBudget >= expense) {
            this.totalBudget = this.totalBudget - expense;
        } else {
            final String msg = "You went bankrupt";
            throw new IllegalArgumentException(msg);
        }
    }

}
