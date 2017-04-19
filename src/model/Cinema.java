package model;

import java.util.List;
import java.util.Set;

/**
 * This interface represents a cinema.
 * 
 */
public interface Cinema {

     /**
     * 
     *  @param name
     *          the name of the film.
     *
     *  remove a film from the list.
     */
    void removeFilm(String name);

     /**
     * @param name
     *          the name of the film.
     *
     *  add a film in the list.
     */
    void buyFilm(String name);

     /**
     *  add a film to watch in a room.
     */
    void addInRoom();

     /**
     * Return a list of film.
     * 
     * @return the list of film bought by the director.
     */
    Set<String> getFilmList();

     /**
     * Return a list of rooms.
     * 
     * @return the list of rooms inside the cinema.
     */
    List<?> getRoomList();

}
