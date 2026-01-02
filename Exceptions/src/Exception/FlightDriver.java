package Exception;

public class FlightDriver {

	public static void main(String[] args)  {
		DomesticFlight d=new DomesticFlight(50);
		try {
			d.ticketBooking("Ajay",5);
		} catch (InvalidNameException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SeatNotAvailableException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		InternationalFlight i=new InternationalFlight(50);
		try {
			i.ticketBooking("Vijay",5);
		} catch (InvalidNameException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SeatNotAvailableException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		CharterFlight c=new CharterFlight(50);
		try {
			c.ticketBooking("Raju",2);
		} catch (InvalidNameException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SeatNotAvailableException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		// TODO Auto-generated method stub

	}

}

