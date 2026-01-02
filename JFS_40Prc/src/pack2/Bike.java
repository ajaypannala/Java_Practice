package pack2;

public class Bike extends Tvs {
	String B_name="pulsar";
	int B_number1=1256;
	public Bike() {
		super();
		System.out.println("from child Class");
	}
	public void Stop() {
		System.out.println("stop");
	}
	public void details() {
		System.out.println(super.T_name);
		System.out.println(super.T_number);
		super.Starting();
	}

}
