package Pack1;

public class mobile {
	static String mobile_name = "realme";
	double version = 2.0;
	String color = "White";
	String ram = "8GB";
	static String model = "realme14";
	double price = 20000.0;

	public static void main(String[] args) {
		System.out.println(mobile_name);// static variable
		System.out.println(model);
		// TODO Auto-generated method stub
		mobile m = new mobile();
		System.out.println(m.version);// non static variable
		System.out.println(m.color);
		System.out.println(m.ram);
		System.out.println(m.price);
		

	}

}
