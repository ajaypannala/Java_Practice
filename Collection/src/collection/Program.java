package collection;
import java.util.*;

public class Program {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the num");
		int num=sc.nextInt();
		Queue<Integer> l=new LinkedList<>();
		for(int i=1;i<=num;i++) {
			System.out.println("Enter the numbers:");
			l.add(sc.nextInt());
			
		}
		System.out.println(l);
		System.out.println(l.peek());
		
		// TODO Auto-generated method stub

	}

}
