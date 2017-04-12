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
     * @param name of the movie.
     * @param length of the movie.
     * @param genre of the movie.
     * @param over14 if this movie can't be seen from people that are less than 14.
     * @param threeDim if this movie can be screening in 3D.
     * @param cost of the movie for the cinema's owner that wants to buy it.
     * @throws NewFilmException if the film the owner wants to buy is already in the movie list.
     */
    void buyNewFilm(Cinema cinema, String name, int length, String genre, 
            boolean over14, boolean threeDim, int cost) throws NewFilmException;

    /**
     * It is used to set the chosen film in the chosen room.
     * @param room in which insert the film.
     * @param film the film chosen by the owner for the room.
     */
    void setFilmInRoom(Room room, Film film);
}
