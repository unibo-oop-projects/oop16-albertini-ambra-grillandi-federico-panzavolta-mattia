package model;

import model.BookingImpl.Discount;
import utilities.Genre;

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

     /**
     * Choose the film that you want to see.
     */
    void setFilm(Film film);

     /**
     * Return the price of the tickets.
     * 
     * @return the total price of the tickets bought with discount applied
     */
    void computePrice(Discount dis, Genre g, Balance b);

     /**
     * Return true if the room is full.
     * 
     * @return true if there are no more tickets to buy 
     */
    Boolean isFull();
}
