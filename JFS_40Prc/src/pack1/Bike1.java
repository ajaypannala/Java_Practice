package pack1;

public class Bike1 {
	public static void Starting(int v_no,String b_name) {
		System.out.println(v_no+" "+b_name);
	}
	public static void Starting(int v_no,String model,double price) {
		System.out.println(v_no+" "+model+" "+price);
	}
	public static void Starting(double price) {
		System.out.println(price);
		
	}

	public static void main(String[] args) {
		Starting(1234,"pulsar");
		Starting(1234,"150CC",200000);
		Starting(100000);
		// TODO Auto-generated method stub

	}

}
