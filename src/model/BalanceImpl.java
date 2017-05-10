package model;

/**
 * 
 * This is an implementation of {@link model.Balance}.
 * 
 */
public class BalanceImpl implements Balance {

    private static final int INITIAL_BUDGET = 10000;

    private final int totalBudget;
    private int boxOffice;
    private int expense;
    private final int ticketCost;
    
    public BalanceImpl(final int ticketCost) {
    	this.ticketCost = ticketCost;
    	this.totalBudget = INITIAL_BUDGET;
    }
    
    @Override
    public int getBudget() {
        return this.totalBudget;
    }

    @Override
    public int getBoxOffice() {
        return this.boxOffice;
    }

    @Override
    public int getExpense() {
        return this.expense;
    }

    @Override
    public void incBoxOffice(int nTickets) {
    	this.boxOffice = this.boxOffice + nTickets * this.ticketCost;
    }

    @Override
    public int incExpense(Film film) {
        return 0;
    }

    @Override
    public int computeBudget() {
        return 0;
    }

}
