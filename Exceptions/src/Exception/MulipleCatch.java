package Exception;

public class MulipleCatch {

	public static void main(String[] args) {
		int a=10;
		int b=0;
		try {
			int c=a/b;
			System.out.println(c);
		}
		catch(NullPointerException e) {
			System.out.println("Catch 1");
			
		}
		catch(ArithmeticException e) {
			System.out.println("Catch 2");
		}
		catch(StringIndexOutOfBoundsException e) {
			System.out.println("Catch 3");
			
		}
		// TODO Auto-generated method stub

	}

}
