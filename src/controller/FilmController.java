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

    /**
     * It is used to set the chosen film in the chosen room.
     * @param cinema in which insert the film.
     * @param film the film chosen by the owner for the room.
     */
    void setFilmInRoom(Cinema cinema, Film film);
}
