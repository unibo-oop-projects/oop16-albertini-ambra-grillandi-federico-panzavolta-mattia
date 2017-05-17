package model;
/**
 * This interface represents the booking of the tickets for the cinema.
 * 
 */
public interface Booking {

     /**
     * Choose if you buy tickets online.
     * 
     * @return true if you choose to buy tickets online
     */
    Boolean setOnline();

    void setRoom (Room room);
    
     /**
     * Choose the film that you want to see.
     */
    void setFilm(Film film);

     /**
     * Return the price of the tickets.
     * 
     * @return the total price of the tickets bought with discount applied
     */
    double computePrice(Discount dis, Balance b);
}
