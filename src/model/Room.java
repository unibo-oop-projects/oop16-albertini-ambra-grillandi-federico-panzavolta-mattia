package model;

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
    Film getFilm();

    /**
     *  Set the film in the room.
     *
     *  @param film
     *         the film that you can watch in this room
     */
    void setFilm(Film film);

    /**
     *  Set the number of times you can watch this film during the same day.
     *
     *  @param filmLength
     *          the length of the film
     *  @return the number of screenings of this film in the room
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
