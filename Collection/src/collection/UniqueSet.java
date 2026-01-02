package collection;
import java.util.*;

public class UniqueSet {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Plz enter the num");
		int n=sc.nextInt();
		String name=sc.nextLine();
		HashSet<String>hash=new HashSet<>();
		for(int i=1;i<=n;i++) {
			System.out.println("Plz enter the name");
			hash.add(sc.nextLine());
		}
		System.out.println(hash.size());
		System.out.println(hash);
		
		
		
		// TODO Auto-generated method stub

	}

}
