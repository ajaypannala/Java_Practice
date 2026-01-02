package pack1;

public class BankAccount {
	double balance;
	public BankAccount(double balance) {
		this.balance=balance;
	}
	
	public  void deposite(double amount) {
		balance +=amount;
		System.out.println(amount);
		System.out.println(balance);
	}
	public void withdraw(double amount) {
		balance -= amount;
		System.out.println(amount);
		System.out.println(balance);
	}


	public static void main(String[] args) {
		BankAccount b=new BankAccount(2000);
		b.deposite(5000);
		b.withdraw(400);
		// TODO Auto-generated method stub

	}

}
