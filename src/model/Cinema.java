package model;

import java.util.List;

/**
 * This interface represents a cinema.
 * 
 */
public interface Cinema {

     /**
     *  remove a film from the list.
     */
    void removeFilm();

     /**
     *  add a film in the list.
     */
    void buyFilm();

     /**
     *  add a film to watch in a room.
     */
    void addInRoom();

     /**
     * Return a list of film.
     * 
     * @return the list of film bought by the director.
     */
    List<?> getFilmList();

     /**
     * Return a list of rooms.
     * 
     * @return the list of rooms inside the cinema.
     */
    List<?> getRoomList();

}
