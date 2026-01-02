package pack5; 

public abstract class BankAccount {
	 int balance;
	 String ac_name;
	 BankAccount(int balance,String ac_name){
		 this.balance=balance;
		 this.ac_name=ac_name;
	 }
	 public void deposite(int ammount) {
		 balance +=ammount;
		 System.out.println("deposite"+" "+balance);
		 
	 }
	 public void withdraw(int ammount) {
		 balance -= ammount;
		 System.out.println("withdraw"+" "+balance);
	 }
	 public abstract void  intrest();
	 

}
