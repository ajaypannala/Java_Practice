package pack1;

public class Metods {
	int id=23456;
	String name="Ajay";
	public void running() {
		System.out.println("method running");
	}
	public static void sleeping(String name) {
		System.out.println(name);
	}

	public static void main(String[] args) {
		sleeping("Ajay");
		Metods obj=new Metods();
		obj.running();
		// TODO Auto-generated method stub

	}

}
