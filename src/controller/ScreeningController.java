package controller;

import java.util.List;
import java.util.Map;

/**
 * It is the interface used to set the screenings.
 *
 */
public interface ScreeningController {

    /**
     * @return the list of screenings for all the rooms of the cinema.
     */
    List<Integer> getScreeningList();

    /**
     *
     * It sets the position of the seats in the room for all the screenings.
     *
     * @param map
     *            the new map modified after booking seats.
     * @param screening
     *            in which they are booked seats.
     * @param room
     *            the room in which they want to go.
     */
    void setSeatsPosition(Map<Character, List<Boolean>> map, int screening, int room);

    // /**
    // *
    // * @return the list of the seats position in all the rooms of the cinema.
    // * The list contains the lists of seat maps because there is a map for each screening in a room.
    // */
    // //The list of Boolean is used to set the seat at false when it is booked.
    // List<List<Map<Character, List<Boolean>>>> getSeatsPosition();

    // /**
    // *
    // * @param room the number of the room in which they want to go.
    // * @param screening they want to book.
    // * @param nTickets they want to buy.
    // * @return the seats map for that screening.
    // * @throws ScreeningException if there aren't enough empty seats.
    // */
    // Map<Character, List<Boolean>> selectScreening(int room, int screening, int nTickets)
    // throws ScreeningException;
    //
    // /**
    // *
    // * @param seat that the user wants to book.
    // * @throws BookingException if the seat is already booked.
    // * @return true if the seat can be booked.
    // */
    // boolean bookingSeat(boolean seat) throws BookingException;

    // /**
    // * It counts the number of empty seats for each screening.
    // */
    // void setNSeats();
    //
    // /**
    // * @return the number of empty seats for each screening.
    // */
    // List<List<Integer>> getNSeats();

    /**
     * It returns the number of empty seats in that room for that screening.
     *
     * @param screening
     *            the room map for that screening.
     * @return the number of empty seats.
     */
    int emptySeats(Map<Character, List<Boolean>> screening);

    /**
     * It is used to return at the user the screenings for a specified room.
     *
     * @param pos
     *            the room in which they want to book seats.
     * @return the list of screenings for that room.
     */
    List<Map<Character, List<Boolean>>> getScreeningListForRoom(int pos);

}