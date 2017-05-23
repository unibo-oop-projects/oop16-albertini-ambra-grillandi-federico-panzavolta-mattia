package model;

import java.util.List;

import utilities.Genre;

public class ModelImpl implements Model{

    public static final int MAX_TICKETS = 20;

    private Balance balance;
    private Cinema cinema;
    private Film film;
    private Owner owner;
    private Room room;
    private double expense;
    private double boxOffice;
    private double budget;
    
    public ModelImpl(final int nRooms, final double ticketCost) {
    	this.cinema = new CinemaImpl(nRooms);
    	this.balance = new BalanceImpl(ticketCost);
    	this.owner = new OwnerImpl();
    }

    public Film createFilm(final String name, final int length, final Genre genre, final boolean over14, final boolean threeDimensional) {
    	this.film = new FilmImpl(name, length, genre, threeDimensional, threeDimensional);
    	return this.film;
    }
    
    public Room createRoom(final String roomName, final int seats) {
    	this.room = new RoomImpl(roomName, seats);
    	return this.room;
    }
    
    public Booking createBooking(final Boolean online, final int nTickets, final Room room) {
    	return new BookingImpl(online, nTickets, room);
    }
    
    public Discount createDiscount(final int nUnder14, final int nStudents) {
    	return new DiscountImpl(nUnder14, nStudents);
    }
    
    public Cinema createCinema(final int nRooms) {
    	this.cinema = new CinemaImpl(nRooms);
    	return this.cinema;
    }
    
    public Balance createBalance(final double ticketCost) {
    	this.balance = new BalanceImpl (ticketCost);
    	return this.balance;
    }
    
    public Owner createOwner() {
    	this.owner = new OwnerImpl();
    	return this.owner;
    }
    
    public Balance getBalance() {
        return this.balance;
    }

    public Cinema getCinema() {
        return this.cinema;
    }

    public Film getFilm() {
        return this.film;
    }

    public Owner getOwner() {
        return this.owner;
    }

    public Room getRoom() {
        return this.room;
    }
    
    @Override
    public Film getFilmScreened(final Room roomM) {
        return roomM.getFilmScreened();
    }

    @Override
    public double computePrice(final Booking bookingM, final Discount discountM, final Balance balanceM) {
        return bookingM.computePrice(discountM, balanceM);
    }

    @Override
    public double getExpense() {
        return this.balance.getExpense();
    }
    
    public void setExpense(double expense) {
		this.expense = expense;
	}

    @Override
    public double getBudget() {
        return this.balance.getBudget();
    }
    
    public void setBudget(double budget) {
        this.budget = budget;
    }

    @Override
    public double getBoxOffice() {
        return this.balance.getBoxOffice();
    }
    
    public void setBoxOffice(double boxOffice) {
    	this.boxOffice = boxOffice;
    }

    @Override
    public List<Film> getFilmList() {
        return this.cinema.getFilmList();
    }

    @Override
    public List<Room> getRoomList() {
        return this.cinema.getRoomList();
    }

    @Override
    public void buyFilm(final Film filmM, final Balance balanceM) {
        this.cinema.buyFilm(filmM, balanceM);
    }

    @Override
    public void setFilm(final Film filmM, final Room roomM) {
        roomM.setFilm(filmM);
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
        return this.owner.getOwnerPassword();
    }

    @Override
    public void setOwnerPassword(final String ownerPassword) {
        this.owner.setOwnerPassword(ownerPassword);
    }

    @Override
    public void setStaffPassword(final String staffPassword) {
        this.owner.setStaffPassword(staffPassword);
    }

    @Override
    public String getStaffPassword() {
        return this.owner.getStaffPassword();
    }

}
