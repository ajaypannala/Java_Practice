package Features;

public class AdditionDrive {

	public static void main(String[] args) {
		Addition A=new Addition() {
			public int add(int a,int b) {
				return a+b;
			}
		};
		System.out.println(A.add(5, 10));
		Addition c=(a,b)->a+b;
		System.out.println(c.add(10, 2));
		// TODO Auto-generated method stub

	}

}
