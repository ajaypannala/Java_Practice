package Exception;

public class PaymentDriver {

	public static void main(String[] args) throws InsufficientBalanceException {
		CreaditeCardPayment c1=new CreaditeCardPayment(500);
		c1.pay(600);
		UPIPayment u=new UPIPayment(1000);
		u.pay(500);
		CashPayment c=new CashPayment(2000);
		c.pay(800);
	
		// TODO Auto -generated method stub

	}

}
