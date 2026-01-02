package pack5;

public class MobileDriver {

	public static void main(String[] args) {
		Mobile m= new Mobile();
		System.out.println(m);
		Mobile m1=new Mobile();
		System.out.println(m.equals(m1));
		System.out.println(m.hashCode());
		System.out.println(m1.hashCode());
		// TODO Auto-generated method stub

	}

}
