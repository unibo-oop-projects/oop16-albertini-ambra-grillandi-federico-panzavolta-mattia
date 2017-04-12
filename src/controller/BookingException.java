package controller;

/**
 * It is the exception that is thrown if the chosen seat is already booked.
 * 
 */
public class BookingException extends Exception {

    /**
     * 
     */
    private static final long serialVersionUID = 262363762886829973L;

    @Override
    public String getMessage() {
        return "This seat is already booked.";
    }

}
