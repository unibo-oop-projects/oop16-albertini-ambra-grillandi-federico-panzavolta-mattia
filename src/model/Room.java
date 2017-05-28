package model;

import java.util.List;
import java.util.Map;

/**
 * This interface represents a room.
 * 
 */

public interface Room {

    /**
     *  Update the layout of the room with the seats that are booked.
     *
     *  @param newMapLayout
     *         the layout of the room
     * @return 
     */
    void setLayoutRoom(final Map<Character, List<Boolean>> newMapLayout);

    /**
     * Return the film screened in this room.
     * 
     * @return the film screened in this room
     */
    Film getFilmScreened();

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
     * Return the room layout.
     * 
     * @return the disposition of the seats in this room
     */
    Map<Character, List<Boolean>> getLayoutRoom();

    /**
     * Return the number of seats.
     * 
     * @return the number of seats in this room
     */
    int getSeats();

    /**
     * Reset the layout of the room with all the seats to true (not booked).
     */
    void reset();

    /**
     * Return the name of the room.
     * 
     * @return the name of this room
     */
    String getRoomName();

    /**
     *  Set the number of seats left to book.
     *
     *  @param seatsLeft
     *          the number of seats left to book in this room
     */
    void setSeatsLeftToBook(int seatsLeft);

    /**
     * Return the number of seats left to book.
     * 
     * @return the the number of seats left to book in this room
     */
    int getSeatsLeftToBook();

    /**
     *  Set the status of this room's booked seats.
     *
     *  @param status
     *         true if all the seats in this room are all booked
     */
    void setSeatsStatus(boolean status);

    /**
     * Return true if all the seats in this room are all booked.
     * 
     * @return true if all the seats in this room are all booked
     */
    boolean isFull();
}
