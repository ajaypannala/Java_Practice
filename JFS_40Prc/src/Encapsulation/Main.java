package Encapsulation;

public class Main {

	public static void main(String[] args) {
		BankAccount b=new BankAccount();
		System.out.println(b.getAccount_number());
		System.out.println(b.getBalance());
		System.out.println(b.getPin());
		b.setBalance(100000);
		System.out.println(b.getBalance());
		// TODO Auto-generated method stub

	}

}
