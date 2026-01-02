package Exception;

public class InternationalFlight extends FlightBooking{

	public InternationalFlight(int available_seat) {
		super(available_seat);
		// TODO Auto-generated constructor stub
	}

	@Override
	public void ticketBooking(String passenger_name, int requested_seat)
			throws InvalidNameException, SeatNotAvailableException {
		if(passenger_name == null||passenger_name.isEmpty()) {
			throw new InvalidNameException("Enter Valid Name");
			
		}
		if(requested_seat > available_seat) {
			throw new SeatNotAvailableException("Select Available Seat");
		// TODO Auto-generated method stub
		
	}
		System.out.println("DomesticFlight: select requested seat"+requested_seat);
		available_seat -= requested_seat;
		System.out.println("Available seats"+available_seat);
		System.out.println(passenger_name);
		
		// TODO Auto-generated method stub
		
	}

}
