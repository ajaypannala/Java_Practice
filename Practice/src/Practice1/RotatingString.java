package Practice1;

public class RotatingString {
	public static String Rotate(String s,int k) {
		int n=s.length();
		String last=s.substring(k,n);
		String fist=s.substring(0, k);
		return last+fist;
	}

	public static void main(String[] args) {
		String s="doselect";
		int k=2;
		System.out.println(Rotate(s,k));
		// TODO Auto-generated method stub

	}

}
