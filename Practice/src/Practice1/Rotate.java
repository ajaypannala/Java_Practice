package Practice1;

public class Rotate {
	public static String right(String s,int k) {
		int n=s.length();
		char[] arr=new char[n];
		k=k%n;
		
		for(int i=0;i<n;i++) {
			arr[(i-k+n)%n]=s.charAt(i);
		}
		
		return new String(arr);
	}

	public static void main(String[] args) {
		String s="doselect";
		int k=2;
		System.out.println(right(s,k));
		// TODO Auto-generated method stub

	}

}
