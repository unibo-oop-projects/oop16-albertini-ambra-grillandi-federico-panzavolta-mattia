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
 * It extends SetUserImpl setting and getting the password for the staff.
 */
public class SetStaff extends SetUserImpl {

    private static final String STAFF_STR = "STAFF: ";

    /**
     * It is the constructor of the class SetStaff.
     */
    public SetStaff() {
        super();
    }

    @Override
    protected String getPassword() {
        if (CreateCinema.getCinema().getStaffPassword() == null) {
            CreateCinema.getCinema().setStaffPassword(read(CreateCinema.FILE_O));
        }
        return CreateCinema.getCinema().getStaffPassword();
    }

    @Override
    protected void setPassword(final String password) {
        CreateCinema.getCinema().setStaffPassword(password);
    }

    @Override
    public void save(final String fileName) {
        final String text = STAFF_STR + getPassword();
        try (BufferedWriter w = new BufferedWriter(new FileWriter(fileName, true))) {
            w.write(text);
        } catch (final IOException e) {
            System.err.println("ERRORE " + e.getMessage());
        }
    }

    @Override
    public String read(final String fileName) {
        try (BufferedReader r = new BufferedReader(new FileReader(fileName))) {
            final List<String> list = new ArrayList<>(
                    Arrays.asList(r.lines().filter(l -> l.contains(STAFF_STR)).toArray(String[]::new)));
            if (list.size() != 0) {
                return list.get(0).substring(STAFF_STR.length());
            }

        } catch (final IOException e) {
            return null;
        }
        return null;
    }
}
