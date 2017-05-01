package model;

import java.util.ArrayList;
import java.util.List;

/**@param <C>
 *            Specific cinema type
 */
public class CinemaImpl<C> implements Cinema<C> {


    private final List<C> rooms = new ArrayList<>();
    private final List<C> films = new ArrayList<>();

    @Override
    public void removeFilm(final C film) {
       this.films.remove(this.films.indexOf(film));

    }

    @Override
    public void buyFilm(final C film) {
       this.films.add(film);

    }

    @Override
    public void addInRoom() {

    }

    @Override
    public List<C> getFilmList() {
        return this.films;
    }

    @Override
    public List<C> getRoomList() {
        return this.rooms;
    }

}
