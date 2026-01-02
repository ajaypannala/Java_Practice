package Exception;

public class NullPointer {
	String name="Ajay";

	public static void main(String[] args) {
		NullPointer n=new NullPointer();
		try {
		n=null;
		System.out.println(n.name);
		}
		catch(NullPointerException e) {
			System.out.println("Exception Catch");
			System.out.println(e.getMessage());
			System.out.println(e.toString());
			e.printStackTrace();
		}

		// TODO Auto-generated method stub

	}

}
