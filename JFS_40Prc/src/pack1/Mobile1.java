package pack1;

public class Mobile1 {
	String name="redmi";
	double price=200000;
	public static void calling() {//static
		System.out.println("We can do voice calling");
	}
	public void chatting(String name) {//non static
		System.out.println("we can do chatting");
	}

	public static void main(String[] args) {
		calling();//static
		Mobile1 m=new Mobile1();//non static
		m.chatting("ajay");
		System.out.println(m.name);
		System.out.println(m.price);
		// TODO Auto-generated method stub

	}

}
