package controller;

import model.Balance;

/**
 * It implements CinemaBalance.
 *
 */
public class CinemaBalanceImpl implements CinemaBalance {

    @Override
    public double getTotBalance(final Balance balance) {
        return balance.getBudget();
    }

    @Override
    public double getCinemaGain(final Balance balance) {
        return balance.getBoxOffice();
    }

    @Override
    public double getCinemaExpense(final Balance balance) {
        return balance.getExpense();
    }
}
