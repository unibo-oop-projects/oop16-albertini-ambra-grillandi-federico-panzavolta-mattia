package model;

import java.util.List;

import utilities.Genre;

/**
 * This interface represents a cinema.
 */
public interface Cinema {

     /**
     * 
     *  @param film
     *          the film to remove.
     *
     *  remove a film from the list.
     */
    void removeFilm(Film film);

     /**
     * @param film
     *          the film to buy.
     *
     *  add a film in the list.
     */
    void buyFilm(Film film, Genre g, Balance b);

     /**
     *  add a film to watch in a room.
     */
    void addInRoom();

     /**
     * Return a list of film.
     * 
     * @return the list of film bought by the director.
     */
    List<Film> getFilmList();

     /**
     * Return a list of rooms.
     * 
     * @return the list of rooms inside the cinema.
     */
    List<Room> getRoomList();

}
