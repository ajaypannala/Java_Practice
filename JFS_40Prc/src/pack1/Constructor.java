package pack1;

public class Constructor {
	int id=5656;
	String name="Ajay";
	String branch="CSE";
	public Constructor() {
		System.out.println("From const1");
	}
	public Constructor(int id,String name) {
		this.id=id;
		this.name=name;
		System.out.println("From const2");
	}

	public static void main(String[] args) {
		Constructor st=new Constructor();
		Constructor st1 = new Constructor(5656,"Ajay");
		// TODO Auto-generated method stub

	}

}
