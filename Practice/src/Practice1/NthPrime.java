package Practice1;

public class NthPrime {

	public static void main(String[] args) {
		int n=5;
		int count=0;
		int num=1;
		int sum=0;
		while(count <n) {
			num++;
			 boolean isPrime=true;
			for(int i=1;i<=Math.sqrt(num);i++) {
				if(num%2==0) {
					isPrime=false;
					break;
				}
			}
			if(isPrime) {
				sum += num;
				count++;
		
			}
			
		}
		System.out.println(n+" "+sum);
		// TODO Auto-generated method stub

	}

}
