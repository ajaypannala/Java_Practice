package Encapsulation;

public class UserDriver {

	public static void main(String[] args) {
		User u=new User();
		System.out.println(u.getUsreName());
		u.setUsreName("hello");
		System.out.println(u.getUsreName());
		u.setPassward(123456789);
		System.out.println(u.getPassward());
		
		// TODO Auto-generated method stub

	}

}
