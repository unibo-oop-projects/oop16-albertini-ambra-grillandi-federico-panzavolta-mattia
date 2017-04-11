package controller;

import java.util.List;

import model.Cinema;
import model.Film;

/**
 * Implementation for FilmController.
 */
public class FilmControllerImpl implements FilmController {

    @Override
    public List<Film> addFilmList(final Cinema cinema) {
        return cinema.getFilmList();
    }

    @Override
    public void setFilmInRoom(final Cinema cinema, final Film film) {
    }

}
