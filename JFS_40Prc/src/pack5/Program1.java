package pack5;

public class Program1 {

	public static void main(String[] args) {
		Program1 p=new Program1();
		System.out.println(p);
		Program1 p1=new Program1();
		Program1 p2=p1;
		System.out.println(p2.equals(p1));
		System.out.println(p.hashCode());
		System.out.println(p1.hashCode());// TODO Auto-generated method stub

	}

}
