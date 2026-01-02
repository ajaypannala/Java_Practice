package collection;

import java.util.ArrayList;
import java.util.List;

public class Indigo {
	String flight_num;
	String destination;
	List<String> list=new ArrayList<>();
	public Indigo(String flight_num,String destination) {
		this.flight_num=flight_num;
		this.destination=destination;
	}
	public void bookingSeat(String name) {
		list.add(name);
		System.out.println(name+" has booked the seat on flight: "+flight_num);
		System.out.println("--------------------------");
	}
	public void showDetails() {
		for(String passenger:list)
			System.out.println("Passenger details on flight: "+flight_num+" are " +passenger);
	}
	public void cancelSeat(String name) {
		list.remove(name);
		System.out.println(name+" has cancel the seat on flight: "+flight_num);
	}
	

}
