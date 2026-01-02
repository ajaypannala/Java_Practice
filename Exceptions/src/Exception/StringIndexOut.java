package Exception;

public class StringIndexOut {

	public static void main(String[] args) {
		String S="vikram";
		try {
		System.out.println(S.charAt(9));
		}
		catch(StringIndexOutOfBoundsException e) {
			System.out.println("Exception handled");
		}
		// TODO Auto-generated method stub

	}

}
