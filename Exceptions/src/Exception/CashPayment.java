package Exception;

public class CashPayment  extends Payment{
	
	public CashPayment(double balence) {
		super(balence);
		// TODO Auto-generated constructor stub
	}
	
	
	@Override
	public void pay(double amount) throws InsufficientBalanceException {
		// TODO Auto-generated method stub
		if(amount > balence) {
			throw new InsufficientBalanceException("Insufficient Balence");
			
		}
		else {
			balence -= amount;
			System.out.println("Payment via CashPayment"+amount);
			System.out.println("current Balence"+balence);
		}
		
	}

}
