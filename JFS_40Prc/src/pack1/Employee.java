package pack1;

public class Employee {
	String e_name;
	int e_id ;
	double e_sal;
	public Employee() {
		System.out.println("1");
		
	}
	public Employee(String e_name) {
		this();
		this.e_name=e_name;
		System.out.println("2");
	}
	public Employee(String e_name,int e_id) {
		this(e_name);
		this.e_id=e_id;
		System.out.println("3");
	}
	public Employee(String e_name,int e_id,double e_sal) {
		this(e_name,e_id);
		this.e_sal=e_sal;
		System.out.println("4");
	}
	
	

	public static void main(String[] args) {
		Employee e=new Employee("ajay",48,6000000);
		// TODO Auto-generated method stub

	}

}
