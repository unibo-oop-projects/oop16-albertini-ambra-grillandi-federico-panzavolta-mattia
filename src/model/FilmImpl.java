package model;

/**
 * 
 * This is an implementation of {@link model.Film}.
 * 
 */
public class FilmImpl implements Film {

    private final String name;
    private final int length;
    private final String genre;
    private final boolean over14;
    private final boolean threeDimensional;
    private final int cost;

    /**
     * Builds a new {@link FilmImpl}.
     * 
     * @param n
     *            the film name
     * @param l
     *            the film length
     * @param g
     *            the film genre
     * @param o
     *            the film is rated 14
     * @param t
     *            the film is 3D
     * @param c
     *            the film cost
     *
     */
    public FilmImpl(final String n, final int l, final String g, final boolean o, final boolean t, final int c) {
        this.name = n;
        this.length = l;
        this.genre = g;
        this.over14 = o;
        this.threeDimensional = t;
        this.cost = c;
    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public int getLenght() {
        return this.length;
    }

    @Override
    public String getGenre() {
        return this.genre;
    }

    @Override
    public Boolean isOver14() {
        return this.over14;
    }

    @Override
    public Boolean is3D() {
        return this.threeDimensional;
    }

    @Override
    public int getCost() {
        return this.cost;
    }

}
