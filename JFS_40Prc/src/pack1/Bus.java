package pack1;

public class Bus {
	String bus_no="TG1234";
	String driver="Uday";
	int seat=56;


	public Bus() {
		System.out.println("const1");
		
	}

	public Bus(String bus_no,String driver) {
		this.bus_no=bus_no;
		this.driver=driver;
		System.out.println("const2");
		
	}

	public Bus(int seat) {
		this.seat=seat;
		System.out.println("const3");
		
	}

	public Bus(String driver) {
		this.driver=driver;
		System.out.println("const5");
	
	}

	public static void main(String[] args) {
		Bus b=new Bus();
		Bus b1=new Bus("TG1234","Uday");
		Bus b2=new Bus(56);
		Bus b3=new Bus("uday");
		System.out.println(b3.driver);
		// TODO Auto-generated method stub

	}

}
