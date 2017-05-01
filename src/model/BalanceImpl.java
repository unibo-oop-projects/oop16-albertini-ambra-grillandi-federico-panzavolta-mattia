package model;

public class BalanceImpl implements Balance{

    private static final int INITIAL_BUDGET = 10000;

    private final int totalBudget = INITIAL_BUDGET;
    private final int boxOffice;
    private final int expense;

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
    public int incBoxOffice() {
        return 0;
    }

    @Override
    public int incExpense() {
        return 0;
    }

    @Override
    public int computeBudget() {
        return 0;
    }

}
