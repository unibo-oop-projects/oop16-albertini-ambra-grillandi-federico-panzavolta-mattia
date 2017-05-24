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
 * It extends SetUserImpl setting and getting the password for the owner.
 */
public class SetOwner extends SetUserImpl {

    private static final String OWNER_STR = "OWNER: ";

    /**
     * It is the constructor of the class SetOwner.
     */
    public SetOwner() {
        super();
    }

    @Override
    protected String getPassword() {
        if (CreateCinema.getCinema().getOwnerPassword() == null) {
            CreateCinema.getCinema().setOwnerPassword(readPassword());
        }
        return CreateCinema.getCinema().getOwnerPassword();
    }

    @Override
    protected void setPassword(final String password) {
        CreateCinema.getCinema().setOwnerPassword(password);

    }

    @Override
    protected void savePassword() {
        try (BufferedWriter w = new BufferedWriter(new FileWriter(CreateCinema.FILE_O, true))) {
            w.append(OWNER_STR + getPassword());
            w.newLine();
        } catch (final IOException e) {
            System.err.println("ERRORE " + e.getMessage());
        }
    }

    @Override
    protected String readPassword() {
        try (BufferedReader r = new BufferedReader(new FileReader(CreateCinema.FILE_O))) {
            final List<String> list = new ArrayList<>(
                    Arrays.asList(r.lines().filter(l -> l.equals("OWNER: *")).toArray(String[]::new)));
            if (list.size() != 0) {
                return list.get(0).substring(OWNER_STR.length());
            }
        } catch (final Exception e) {
            return null;
        }
        return null;
    }
}
