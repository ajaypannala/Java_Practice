package Pack1;

public class reverse {

	public static void main(String[] args) {
		int num = 121;
		int a=num;
		int rev=0;
		while(num>0) {
			int rem = num%10;
			rev = (rev*10)+rem;
			num = num/10;
		}

		System.out.println(rev);
		if(a == rev) {
			System.out.println("palindrom");
		}
		else {
			System.out.println("not");
		}
		// TODO Auto-generated method stub

	}

}
