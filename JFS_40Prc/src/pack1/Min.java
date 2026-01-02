package pack1;
import java.util.Scanner;

public class Min {
	public static int minimum(int a,int b) {
		if(a>b) {
			return b;
		}else
			return a;
		
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int b=sc.nextInt();
		System.out.println(minimum(a,b));
		
		// TODO Auto-generated method stub

	}

}
