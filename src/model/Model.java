package model;

import java.util.List;

public interface Model {
	
	Film getFilm();
	
	double computePrice();
	
	double getExpense();
	
	double getBudget();
	
	double getBoxOffice();

	Discount(int nUnder14, int nStudents);
	
	List<Film> getFilmList();
	
	List<Room> getRoomList();
	
	Film();
	
	void buyFilm();
	
	void setFilm();
	
	String getName();
	
	getScreening();
	
	String getOwnerPassword();
	
	void setOwnerPassword(String ownerPassword);
	
	void setStaffPassword(String staffPassword);
	
	String getStaffPassword();
}
