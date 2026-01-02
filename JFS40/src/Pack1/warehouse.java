package Pack1;
import java.util.Scanner;

public class warehouse {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int Stock = sc.nextInt();
		int sales = sc.nextInt();
	
		if(sales>Stock) {
			System.out.println('0');
		}
		else if(Stock%sales==0){
			int days = Stock/sales;
			System.out.println(days);
			
		}
		// TODO Auto-generated method stub

	}

}
