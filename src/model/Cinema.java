package model;

import java.util.List;

/**
 * This interface represents a cinema.
 * 
 * @param <C>
 *            Specific cinema type
 */
public interface Cinema<C> {

     /**
     * 
     *  @param film
     *          the film to remove.
     *
     *  remove a film from the list.
     */
    void removeFilm(C film);

     /**
     * @param film
     *          the film to buy.
     *
     *  add a film in the list.
     */
    void buyFilm(C film);

     /**
     *  add a film to watch in a room.
     */
    void addInRoom();

     /**
     * Return a list of film.
     * 
     * @return the list of film bought by the director.
     */
    List<C> getFilmList();

     /**
     * Return a list of rooms.
     * 
     * @return the list of rooms inside the cinema.
     */
    List<C> getRoomList();

}
