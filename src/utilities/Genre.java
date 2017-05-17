package utilities;

/**
 * It is the enumeration of film genres.
 */
public enum Genre {

    /**
     * Genre: action.
     * Price: 100.    // da modificare
     */
    ACTION(100),
    /**
     * Genre: adventure.
     * Price: 100.
     */
    ADVENTURE(100),
    /**
     * Genre: animation.
     * Price: 100.
     */
    ANIMATION(100),
    /**
     * Genre: comedy.
     * Price: 100.
     */
    COMEDY(100),
    /**
     * Genre: crime.
     * Price: 100.
     */
    CRIME(100),
    /**
     * Genre: drama.
     * Price: 100.
     */
    DRAMA(100),
    /**
     * Genre: fantasy.
     * Price: 100.
     */
    FANTASY(100),
    /**
     * Genre: historical.
     * Price: 100.
     */
    HISTORICAL(100),
    /**
     * Genre: horror.
     * Price: 100.
     */
    HORROR(100),
    /**
     * Genre: mystery.
     * Price: 100.
     */
    MYSTERY(100),
    /**
     * Genre: musical.
     * Price: 100.
     */
    MUSICAL(100),
    /**
     * Genre: romance.
     * Price: 100.
     */
    ROMANCE(100),
    /**
     * Genre: science fiction.
     * Price: 100.
     */
    SCIENCE_FICTION(100),
    /**
     * Genre: thriller.
     * Price: 100.
     */
    THRILLER(100),
    /**
     * Genre: urban.
     * Price: 100.
     */
    URBAN(100),
    /**
     * Genre: western.
     * Price: 100.
     */
    WESTERN(100);

    private final double price;

    Genre(final double price) {
        this.price = price;
    }

    /**
     * It returns the price of a genre.
     * @return the price.
     */
    public double getPrice() {
        return this.price;
    }
}
