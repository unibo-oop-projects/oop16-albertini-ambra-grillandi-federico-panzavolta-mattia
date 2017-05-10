package model;

import java.util.List;

/**
 * This interface represents a room.
 * 
 */

public interface Room {

    /**
     * Return the film.
     * 
     * @return this film details
     */
    List<Film> getFilm();

    /**
     *  set the film in the room.
     */
    void setFilm(Film film);

    /**
     *  set the number of screening inside the room.
     */
    int setScreening(int filmLength);

    /**
     * Return the number of film screened.
     * 
     * @return the number of film screened inside this room
     */
    int getScreening();

    /**
     * Return the number of seats.
     * 
     * @return the number of seats in this room.
     */
    int getSeats();

}
