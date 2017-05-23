package controller;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import utilities.CreateCinema;

/**
 * It implements CinemaBalance.
 *
 */
public final class CinemaBalance {

    private static final String BALANCE_STR = "BALANCE: ";
    private static final String BOX_OFFICE_STR = "BOX OFFICE: ";
    private static final String EXPENSE_STR = "EXPENSE: ";

    private CinemaBalance() {
    }

    /**
     * @return the budget of the cinema.
     */
    public static double getTotBalance() {
        Double budget = CreateCinema.getCinema().getBudget();
        if (budget.equals(0.0)) {
            budget = readBalance(BALANCE_STR);
        }
        return budget;
    }

    /**
     * @return the gain of the cinema considering how much is earned with the tickets sold.
     */
    public static double getCinemaBoxOffice() {
        Double boxOffice = CreateCinema.getCinema().getBoxOffice();
        if (boxOffice.equals(0.0)) {
            boxOffice = readBalance(BOX_OFFICE_STR);
        }
        return boxOffice;
    }

    /**
     * @return the expense of the cinema considering the cost of the movies.
     */
    public static double getCinemaExpense() {
        Double expense = CreateCinema.getCinema().getExpense();
        if (expense.equals(0.0)) {
            expense = readBalance(EXPENSE_STR);
        }
        return expense;
    }

    /**
     * It saves the balance and its informations in the file.
     */
    public static void saveBalance() {
        try (BufferedWriter w = new BufferedWriter(new FileWriter(CreateCinema.FILE, true))) {
            w.newLine();
            w.write(BALANCE_STR + getTotBalance());
            w.write(BOX_OFFICE_STR + getCinemaBoxOffice());
            w.write(EXPENSE_STR + getCinemaExpense());
        } catch (final IOException e) {
            System.err.println("ERRORE " + e.getMessage());
        }
    }

    private static double readBalance(final String check) {
        try (BufferedReader r = new BufferedReader(new FileReader(CreateCinema.FILE))) {
            final double d = Double
                    .parseDouble(r.lines().filter(l -> l.contains(check)).toString().substring(check.length()));
            switch (check) {
            case BALANCE_STR:
                CreateCinema.getCinema().setBudget(d);
                break;
            case BOX_OFFICE_STR:
                CreateCinema.getCinema().setBoxOffice(d);
                break;
            default:
                CreateCinema.getCinema().setExpense(d);
            }
            return d;
        } catch (final IOException e) {
            return 0;
        }
    }
}
