package model;

import java.util.List;

public class ModelImpl implements Model{

    private static final int MAX_TICKETS = 20;

    private final Balance balance;
    private final Booking booking;
    private final Cinema cinema;
    private final Film film;
    private final Owner owner;
    private final Room room;

    public ModelImpl() {
        balance = new BalanceImpl(0);
        booking = new BookingImpl(null, 0, null);
        cinema = new CinemaImpl(0);
        film = new FilmImpl(null, 0, null, false, false);
        owner = new OwnerImpl();
        room = new RoomImpl(null, 0);
    }

    @Override
    public Film getFilmScreened() {
        return room.getFilmScreened();
    }

    @Override
    public double computePrice(final Discount dis, final Balance b) {
        return booking.computePrice(dis, b);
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
    public String getName() {
        return film.getName();
    }

    @Override
    public int getScreening() {
        return room.getScreening();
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
