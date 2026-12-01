package in.nikhil.project.surge_and_fleet;

public class User {
	private int id;
	private String username;
	private String address;
	private String phone;
	private boolean isAvailable;
	public User(int id, String username, String address, String phone) {
		this.id = id;
		this.username = username;
		this.address = address;
		this.phone = phone;
		this.isAvailable = true;
	}
	
	public boolean isAvailable() {
		return isAvailable;
	}

	public void setAvailable(boolean isAvailable) {
		this.isAvailable = isAvailable;
	}

	public int getId() {
		return id;
	}
	public String getUsername() {
		return username;
	}
	public String getAddress() {
		return address;
	}
	public String getPhone() {
		return phone;
	}
	
	
	
}
