package Exception;

public abstract class Payment {
	double balence;
	public Payment(double balence) {
		this.balence=balence;
	}
	public abstract void pay(double amount)throws InsufficientBalanceException;


}
