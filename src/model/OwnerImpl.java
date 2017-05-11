package model;

public class OwnerImpl implements Owner{
	
	private String ownerPassword;
	private String staffPassword;
	
	public String getOwnerPassword() {
		return ownerPassword;
	}
	
	public void setOwnerPassword(String ownerPassword) {
		this.ownerPassword = ownerPassword;
	}
	
	public String getStaffPassword() {
		return staffPassword;
	}
	
	public void setStaffPassword(String staffPassword) {
		this.staffPassword = staffPassword;
	}

}
