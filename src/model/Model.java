package model;

import java.util.List;
import java.util.Map;

import utilities.Genre;

/**
 * This interface represents the model.
 * 
 */
public interface Model {

	Film createFilm(String name, int length, Genre genre, boolean over14, boolean threeDimensional);
	
	Room createRoom(String roomName, int seats);
	
	Booking createBooking(Boolean online, int nTickets, Room room);
	
	Discount createDiscount(int nUnder14, int nStudents);
	
	Balance createBalance(double ticketCost);
	
	Cinema createCinema(int nRooms);
	
	Owner createOwner();
	
	Balance getBalance();
	
	Cinema getCinema();
	
	Owner getOwner();

    /**
     * Return the film.
     * 
     * @return this film details
     */
    Film getFilmScreened(Room roomM);

    /**
     * Return the price of the tickets.
     * 
     * @return the total price of the tickets bought with discount applied
     */
    double computePrice(Booking bookingM, Discount dis, Balance b);

    /**
     * Return the cost to buy a film.
     * 
     * @return the cost to buy a film
     */
    double getExpense();

    void setExpense(double expense);
    
    /**
     * Return the budget of the multiplex.
     * 
     * @return the budget of the multiplex
     */
    double getBudget();

    void setBudget(double budget);
    
    /**
     * Return the total box office.
     * 
     * @return the money earned with the sell of the tickets
     */
    double getBoxOffice();
    
    void setBoxOffice(double boxOffice);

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

    /**
     * @param film
     *          the film to buy.
     *
     *  add a film in the list.
     */
    void buyFilm(Film film);

   /**
     *  Set the film in the room.
     *
     *  @param film
     *         the film that you can watch in this room
     */
   void setFilm(Film filmM, Room roomM);

    /**
     * Return the film's name.
     * 
     * @return the name of this film
     */
    String getName(Film filmM);

    int getLength(Film filmM);
    
    Genre getGenre(Film filmM);
    
    Boolean isOver14(Film filmM);
    
    Boolean is3D(Film filmM);
    /**
     * Return the number of film screened.
     * 
     * @return the number of film screened inside this room
     */
    int getScreening(Room roomM);

   /**
     * Return the owner's password.
     * 
     * @return the password used by the owner
     */
    String getOwnerPassword();

    /**
     * Set the owner's password.
     * 
     * @param ownerPassword
     *            the password of the multiplex's owner
     */
    void setOwnerPassword(String ownerPassword);

    /**
     * Set the staff's password.
     * 
     * @param staffPassword
     *             the password of the multiplex's staff
     */
    void setStaffPassword(String staffPassword);

    /**
     * Return the staff's password.
     * 
     * @return the password used by the staff
     */
    String getStaffPassword();
    
    Map<Character, List<Boolean>> getLayoutRoom(Room room);
    
    void setLayoutRoom(Map<Character, List<Boolean>> newMapLayout, Room room);
    
    String getRoomName(Room room);
    
    int getSeats(Room room);
    
    void addRoom(Room room);
    
    void removeFilm(Film film);
    
    double getTicketCost();
    
   
    
    
}
