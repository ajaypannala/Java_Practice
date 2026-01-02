package Exception;

public class CreaditeCardPayment extends Payment {

	public CreaditeCardPayment(double balence) {
		super(balence);
		// TODO Auto-generated constructor stub
	}

	public void pay(double amount) throws InsufficientBalanceException {
		if(amount > balence) {
			throw new InsufficientBalanceException("Insufficient Balence");
			
		}
		else {
			balence -= amount;
			System.out.println("Payment via CreaditCard"+amount);
			System.out.println("current Balence"+balence);
		}
		// TODO Auto-generated method stub
		
	}

}
