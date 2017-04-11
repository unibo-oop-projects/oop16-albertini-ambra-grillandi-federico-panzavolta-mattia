package controller;

import java.util.List;

import model.Cinema;
import model.Film;

/**
 * 
 * It is the interface used to choose movies for the cinema.
 *
 */
public interface FilmController {

    /**
     * It is used to select a movie from the movie list.
     * @param cinema the cinema in which add movies
     * @return the list of the possible movies.
     */
    List<Film> addFilmList(Cinema cinema);
}
