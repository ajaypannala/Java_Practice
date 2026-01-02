package collection;

import java.util.ArrayList;
import java.util.List;

public class Flight {
	String flight_num;
	String desination;
	List<String> list=new ArrayList<>();
	public Flight(String flight_num, String desination ) {
		super();
		this.flight_num = flight_num;
		this.desination = desination;
	}
	public void bookSeat(String p_name) {
		list.add(p_name);
		System.out.println("Passenger: "+p_name+" has booked the seat");
	}
	public void cancelSeat(String p_name) {
		list.remove(p_name);
		System.out.println("Passenger: "+p_name+" has canceled the booking");
	}
	public void showDetails() {
		for(String passenger:list) {
			System.out.println("Passenger Details on Flight: "+flight_num+" on "+list);
		}
	}
	
}