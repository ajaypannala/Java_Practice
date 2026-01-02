package Exception;

public class Arithmatic {

	public static void main(String[] args) {
		System.out.println("Program Started...");
		int a=10;
		System.out.println(a);
		int b=0;
		System.out.println(b);
		try {
		int c=a/b;
		System.out.println(c);}
		catch(ArithmeticException e) {
			System.out.println("Exception handled");
			System.out.println(e.getMessage());
			e.printStackTrace();
		}finally{
		System.out.println("Program Ended....");
		}
		// TODO Auto-generated method stub

	}

}
