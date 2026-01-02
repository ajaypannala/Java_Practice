package atm;
import java.util.Scanner;

public class UserInterface {
	private static int Status;

	public static void main(String[] args) {
		AtmOperationImp imp = new AtmOperationImp();
		
		Scanner sc = new Scanner(System.in);
		int atmnumber = 123456;
		int atmpin = 9550;
		System.out.println("Enter ATM Number:");
		int atmnumber2 = sc.nextInt();
        System.out.println("Enter the pin");
        int atmpin2 = sc.nextInt();
        if(atmnumber == atmnumber2 && atmpin == atmpin2) {
        	while(true) {
        	System.out.println("1.viewbal \n 2.withdraw \n 3.deposite \n 4.miniStat12345 \n Exit");
        	System.out.println("Enter Choice:");
        	int ch = sc.nextInt();
        	if(ch==1) {
        		imp.Viewbalance();
        	}
        	else if(ch==2) {
        		double withdrawAmount = sc.nextDouble();
        		imp.withdrawAmount(withdrawAmount);
        		
        		
        	}
        	else if(ch==3) {
        		double dipositAmount = sc.nextDouble();
        		imp.dipositAmount(dipositAmount);
        	}
        	else if(ch==4) {
        		imp.viewMiniStatement();
   
        	}
        	else if(ch==5) {
        		System.out.println("Collect your Card \n Thank you!");
        		System.exit(Status);
        	}
        	}
        	
        }
        else {
        	System.out.println("Enter Correct Details");
        }
		
		// TODO Auto-generated method stub

	}

}
