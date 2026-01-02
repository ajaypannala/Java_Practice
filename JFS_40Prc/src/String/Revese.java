package String;

public class Revese {

	public static void main(String[] args) {
		String s="Vikrmadithya";String original=s;
		int n=s.length();
		String rev="";
		for(int i=n-1;i>=0;i--) {
			char ch=s.charAt(i);
			rev +=ch;
		}
		if(original==rev) {
			System.out.println("palindrome");
		}else {
			System.out.println("not palindrome");
		}
		// TODO Auto-generated method stub

	}

}
