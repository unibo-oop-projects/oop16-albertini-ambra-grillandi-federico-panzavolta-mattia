package controller;

import model.Cinema;
import model.CinemaImpl;
import model.Film;
import view.StartingView;

/**
 * This is the main class.
 *
 */
public final class Multiplex {

    private Multiplex() {
    }

    /**
     * Main method.
     * @param args main arguments.
     */
    public static void main(final String[] args) {
        Owner multiplexOwner = new OwnerImpl();
        Cinema multiplexCinema = new CinemaImpl();
        StartingView view = new StartingView(multiplexOwner, multiplexCinema);
    }

}
