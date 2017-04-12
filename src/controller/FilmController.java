package controller;

import java.util.List;

import model.Cinema;
import model.Film;
import model.Room;

/**
 * 
 * It is the interface used to choose movies for the cinema.
 *
 */
public interface FilmController {

    /**
     * It is used to show the movie list.
     * @param cinema the cinema in which add movies
     * @return the list of the possible movies.
     */
    List<Film> addFilmList(Cinema cinema);

    /**
     * It is used to show the room list.
     * @param cinema which contains that list of room.
     * @return the list of room in the cinema.
     */
    List<Room> addRoomList(Cinema cinema);

    /**
     * It is used to buy a new movie and to insert it in the movie list of the cinema.
     * @param cinema in which add the movie.
     */
    void buyNewFilm(Cinema cinema);

    /**
     * It is used to set the chosen film in the chosen room.
     * @param room in which insert the film.
     * @param film the film chosen by the owner for the room.
     */
    void setFilmInRoom(Room room, Film film);
}
