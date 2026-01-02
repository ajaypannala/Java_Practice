package collection;
import java.util.*;

public class VectorLength {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the total num:");
		int n=sc.nextInt();
		sc.nextLine();
		Vector<String> v=new Vector<>();
		for(int i=1;i<=n;i++) {
			System.out.println("Enter Each String:");
			String s=sc.nextLine();
			v.add(s);
		}
		for(int i=0;i<v.size();i++) {
			System.out.print(v.get(i).length()+" ");
		}
		
		// TODO Auto-generated method stub

	}

}
