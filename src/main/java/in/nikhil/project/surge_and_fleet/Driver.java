package in.nikhil.project.surge_and_fleet;

public class Driver {
	private int id;
	private String name;
	private Vechile vechile;
	private String phone;
	private boolean isAvailable;
	//profile,gender etc...
	public Driver(int id, String name, Vechile vechile, String phone) {
		this.id = id;
		this.name = name;
		this.vechile = vechile;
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
	public String getName() {
		return name;
	}
	public Vechile getVechile() {
		return vechile;
	}
	public String getPhone() {
		return phone;
	}
	
}
