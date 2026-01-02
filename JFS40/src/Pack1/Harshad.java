package Pack1;

public class Harshad {

	public static void main(String[] args) {
		int n=18;
		int sum=0;
		int d=0;
		while(n>0) {
			int rem = n%10;
			sum += rem;
			n=n/10;
			d=n%sum;
			
		}
		System.out.println(sum);
		System.out.println(d);

		// TODO Auto-generated method stub

	}

}
