package Pack1;

public class DigitSum {

	public static void main(String[] args) {
		int num=528795;
		int sum = 1;
		while(num>0) {
			int rem = num%10;
			sum = sum*rem;
			num = num/10;
		}
		System.out.println(sum);
		// TODO Auto-generated method stub

	}

}
