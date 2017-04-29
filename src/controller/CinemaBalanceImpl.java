package controller;

import utilities.CreateCinema;

/**
 * It implements CinemaBalance.
 *
 */
public class CinemaBalanceImpl implements CinemaBalance {

    @Override
    public double getTotBalance() {
        return CreateCinema.getBalance().getBudget();
    }

    @Override
    public double getCinemaBoxOffice() {
        return CreateCinema.getBalance().getBoxOffice();
    }

    @Override
    public double getCinemaExpense() {
        return CreateCinema.getBalance().getExpense();
    }
}
