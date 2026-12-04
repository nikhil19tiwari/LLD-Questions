package in.nikhil.project.ticket_holding;

public class Seat {
	private final Integer id;
	private final SeatType seatType;
	private volatile boolean isAvaliable;
	// color,size etc...
	public Seat(int id,SeatType seatType) {
		this.id = id;
		this.seatType=seatType;
		this.isAvaliable = true;
	}
	public void setIsBooked() {
		this.isAvaliable = false;
	}
	public int getId() {
		return this.id;
	}
	public SeatType getSeatType() {
		return this.seatType;
	}
	public boolean isAvaliable() {
		return this.isAvaliable;
	}
	
}
