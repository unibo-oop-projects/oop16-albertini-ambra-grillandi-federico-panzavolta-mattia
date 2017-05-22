package model;

import java.util.List;

public class ModelImpl implements Model{

    private static final int MAX_TICKETS = 20;

    private final Balance balance;
    private final Cinema cinema;
    private final Film film;
    private final Owner owner;
    private final Room room;

    public ModelImpl() {
        balance = new BalanceImpl(0);
        cinema = new CinemaImpl(0);
        film = new FilmImpl(null, 0, null, false, false);
        owner = new OwnerImpl();
        room = new RoomImpl(null, 0);
    }

    public Film createFilm() {
    	return new FilmImpl(null, 0, null, false, false);
    }
    
    public Room ceateRoom() {
    	return new RoomImpl(null, 0);
    }
    
    public Booking createBooking () {
    	return new BookingImpl(null, 0, room);
    }
    
    public Discount createDiscount() {
    	return new DiscountImpl(0, 0);
    }
    
    public Balance getBalance() {
        return balance;
    }

    public Cinema getCinema() {
        return cinema;
    }

    public Film getFilm() {
        return film;
    }

    public Owner getOwner() {
        return owner;
    }

    public Room getRoom() {
        return room;
    }
    
    @Override
    public Film getFilmScreened(final Room roomM) {
        return roomM.getFilmScreened();
    }

    @Override
    public double computePrice(final Booking bookingM, final Discount dis, final Balance b) {
        return bookingM.computePrice(dis, b);
    }

    @Override
    public double getExpense() {
        return balance.getExpense();
    }

    @Override
    public double getBudget() {
        return balance.getBudget();
    }

    @Override
    public double getBoxOffice() {
        return balance.getBoxOffice();
    }

    @Override
    public List<Film> getFilmList() {
        return cinema.getFilmList();
    }

    @Override
    public List<Room> getRoomList() {
        return cinema.getRoomList();
    }

    @Override
    public void buyFilm(final Film film, final Balance b) {
        cinema.buyFilm(film, b);
    }

    @Override
    public void setFilm(final Film film) {
        room.setFilm(film);
    }

    @Override
    public String getName(final Film filmM) {
        return filmM.getName();
    }

    @Override
    public int getScreening(final Room roomM) {
        return roomM.getScreening();
    }

    @Override
    public String getOwnerPassword() {
        return owner.getOwnerPassword();
    }

    @Override
    public void setOwnerPassword(final String ownerPassword) {
        owner.setOwnerPassword(ownerPassword);
    }

    @Override
    public void setStaffPassword(final String staffPassword) {
        owner.setStaffPassword(staffPassword);
    }

    @Override
    public String getStaffPassword() {
        return owner.getStaffPassword();
    }
}
