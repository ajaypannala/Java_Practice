package Exception;

public class UPIPayment extends Payment {

	public UPIPayment(double balence) {
		super(balence);
		// TODO Auto-generated constructor stub
	}

	@Override
	public void pay(double amount) throws InsufficientBalanceException {
		if(amount > balence) {
			throw new InsufficientBalanceException("Insufficient Balence");
			
		}
		else {
			balence -= amount;
			System.out.println("Payment via UPI"+amount);
			System.out.println("current Balence"+balence);
		}
		// TODO Auto-generated method stub
		
	}


}
