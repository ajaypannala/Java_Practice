package Practice1;

public class Prime {

	public static void main(String[] args) {
		for(int m=2;m<20;m++) {
		boolean isPrime=true;
		if(m<=1) {
			isPrime=false;}
			for(int i=2;i<=Math.sqrt(m);i++) {
				if(m%i==0) {
					isPrime=false;
					break;
				}
			}
			if(isPrime) {
				System.out.println(m+" ");}
				
			}

				
			
		
		// TODO Auto-generated method stub

	}
}


