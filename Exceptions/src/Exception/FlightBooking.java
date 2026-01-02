package Exception;

public abstract class FlightBooking {
	int available_seat;
	public FlightBooking(int available_seat) {
		this.available_seat=available_seat;
	}
	public abstract void ticketBooking(String passenger_name,int requested_seat) throws InvalidNameException,SeatNotAvailableException;
}