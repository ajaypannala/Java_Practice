package pack1;

public class Tcs {
	public static boolean isprime(int n) {
		if(n<=1) {
			return false;
		}
		for(int i=2;i*i<=n;i++) {
			if(n%i==0) {
				return false;
			}
			
			
		}
		return true;
	}

	public static void main(String[] args) {
		int n=5;
		if(isprime(n));
		System.out.println(n);
		// TODO Auto-generated method stub

	}

}
