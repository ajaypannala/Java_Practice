package Exception;

public class MethodOverloading {
	int num1;
	public MethodOverloading(int num1) {
		this.num1=num1;
	}
	public MethodOverloading() {
		
	}
	public void add(int num3) {
		int result =num1 +num3;
		System.out.println(result);
	}
	public void add() {
		
		System.out.println("hello");
		
	}

}
