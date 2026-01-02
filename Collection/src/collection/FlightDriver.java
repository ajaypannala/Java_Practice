package collection;

public class FlightDriver {

	public static void main(String[] args) {
		Flight f1=new Flight("6E560","tirupathi");
		Flight f2=new Flight("6E580","Hyd");
		f1.bookSeat("Ajay");
		f2.bookSeat("shiva");
		f1.showDetails();
		f2.showDetails();
		f1.cancelSeat("Ajay");
		f1.showDetails();
		f2.showDetails();
		// TODO Auto-generated method stub

	}

}
