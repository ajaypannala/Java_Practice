package Practice1;
import java.util.*;

public class DigitSum {

	public static void main(String[] args) {
		HashSet<Integer> h=new HashSet<>();
		int num=999;
		
			int sum=0;
		while(num>0) {
			int rem = num%10;
			sum +=rem;
			num /=10;
		
			System.out.print(h.add(sum));
		
		}
		

	}
}

