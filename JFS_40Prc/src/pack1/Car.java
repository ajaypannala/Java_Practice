package pack1;

public class Car {
	String model ;
	double price;
	static String brand=" TATA ";

	public static void main(String[] args) {
		System.out.println(brand);
		Car c=new Car();
		System.out.println(c.model="xuv-600");
		System.out.println(c.price=500000);
		Car b=new Car();
		System.out.println(b.model="xuv-900");
		System.out.println(b.price=100000);
		Car a=new Car();
		System.out.println(a.model="xvs-400");
		System.out.println(a.price=300000);
		
		// TODO Auto-generated method stub

	}

}
