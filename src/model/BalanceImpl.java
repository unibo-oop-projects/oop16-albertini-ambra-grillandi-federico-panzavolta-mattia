package model;

/**
 * 
 * This is an implementation of {@link model.Balance}.
 * 
 */
public class BalanceImpl implements Balance {

    private static final int INITIAL_BUDGET = 10000;

    private final double totalBudget;
    private double boxOffice;
    private double expense;
    private final double ticketCost;
    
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
    public void incBoxOffice(int nTickets) {
    	this.boxOffice = this.boxOffice + nTickets * this.ticketCost;
    }

    @Override
    public double incExpense(Film film) {
        return 0;
    }

    @Override
    public double computeBudget() {
        return 0;
    }

}
