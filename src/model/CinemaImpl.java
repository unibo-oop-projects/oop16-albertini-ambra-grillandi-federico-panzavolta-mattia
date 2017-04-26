package model;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class CinemaImpl implements Cinema {


    private final Set<String> rooms = new HashSet<>();
    private final Set<String> films = new HashSet<>();

    @Override
    public void removeFilm(final String name) {
       films.remove(films.indexOf(name));

    }

    @Override
    public void buyFilm(final String name) {
       films.add(name);

    }

    @Override
    public void addInRoom() {

    }

    @Override
    public Set<String> getFilmList() {
        return this.films;
    }

    @Override
    public Set<String> getRoomList() {
        return this.rooms;
    }

}
