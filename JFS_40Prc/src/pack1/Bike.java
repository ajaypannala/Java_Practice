package pack1;

public class Bike {
	String bike;
	int id;
	double price;
	public Bike() {
		System.out.println("const1");
		
	}
	public Bike(String bike) {
		this();
		this.bike=bike;
		System.out.println("const2");
	}
	public Bike(String bike,int id) {
		this(bike);
		this.id=id;
		System.out.println("const3");
		
	}
	public Bike(String bike,int id,double price) {
		this(bike,id);
		this.price=price;
		System.out.println("const4");
	}
	

	public static void main(String[] args) {
		Bike b=new Bike("ktm",48,120000);
		// TODO Auto-generated method stub

	}

}
