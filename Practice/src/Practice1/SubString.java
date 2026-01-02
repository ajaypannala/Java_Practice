package Practice1;

public class SubString {

	public static void main(String[] args) {
		String s= "abc";
		int n=s.length();
		for(int i=0;i<n;i++) {
			for(int j=i;j<n;j++) {
				System.out.print(",");
				for(int k=i;k<=j;k++) {
				System.out.print(s);
			}
				System.out.println(",");
		}
		// TODO Auto-generated method stub

	}

}
}
