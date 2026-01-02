package pack1;
import java.util.Scanner;

public class Palindrome {
	public static boolean palin(String s) {
		int n=s.length();
		String s1="";
		for(int i=n-1;i>=0;i--) {
			char ch=s.charAt(i);
			s1 +=ch;
		}
		return s.equals(s1);
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in) ;
		String s=sc.nextLine();
		System.out.println(palin(s));
		
		// TODO Auto-generated method stub

	}

}
