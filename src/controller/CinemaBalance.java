package controller;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import utilities.CreateCinema;

/**
 * It implements CinemaBalance.
 *
 */
public final class CinemaBalance {

    private static final double MAX_BUDGET = 10000.00;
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
        if (budget.equals(MAX_BUDGET)) {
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
        try (BufferedWriter w = new BufferedWriter(new FileWriter(CreateCinema.FILE_B))) {
            // It will save budget, box office and expense in different lines,
            // after a string used to recognize them.
            w.write(BALANCE_STR + String.valueOf(CreateCinema.getCinema().getBudget()));
            w.newLine();
            w.write(BOX_OFFICE_STR + String.valueOf(CreateCinema.getCinema().getBoxOffice()));
            w.newLine();
            w.write(EXPENSE_STR + String.valueOf(CreateCinema.getCinema().getExpense()));
            w.newLine();
        } catch (final IOException e) {
            System.err.println("ERRORE " + e.getMessage());
        }
    }

    /**
     * It reads the budget, the box office or the expense from file, using check to know which field of balance it has
     * to read.
     *
     * @param check
     *            is a string that is used to read budget, box office or expense from file.
     * @return the value read.
     */
    private static double readBalance(final String check) {
        try (BufferedReader r = new BufferedReader(new FileReader(CreateCinema.FILE_B))) {
            // Creation of a list with the lines of the file that contain the string contained also in check.
            final List<String> str = new ArrayList<>(
                    Arrays.asList(r.lines().filter(l -> l.contains(check)).toArray(String[]::new)));
            final double d = Double.parseDouble(str.get(0).substring(check.length()));
            switch (check) {
            // If the string is equal to the value of BALANCE_STR it will set the budget.
            case BALANCE_STR:
                CreateCinema.getCinema().setBudget(d);
                break;
            // If the string is equal to the value of BOX_OFFICE_STR it will set the box office.
            case BOX_OFFICE_STR:
                CreateCinema.getCinema().setBoxOffice(d);
                break;
            // If the string is not equal to BALANCE_STR and BOX_OFFICE_STR, it will set the expense.
            default:
                CreateCinema.getCinema().setExpense(d);
            }
            System.out.println(d);
            return d;
        } catch (final IOException e) {
            return 0;
        }
    }
}
