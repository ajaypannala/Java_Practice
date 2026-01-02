package pack5;

public class BankDriver {
	public static void main(String args[]) { 
	SavingAccount s=new SavingAccount(1000,"ajay");
	s.deposite(5000);
	s.withdraw(1000);
	s.intrest();
	CurrentAccount c=new CurrentAccount(2000,"Vijay");
	c.deposite(3000);
	c.withdraw(500);
	c.intrest();
	

}
}
