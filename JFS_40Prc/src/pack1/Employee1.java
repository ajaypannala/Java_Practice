package pack1;

public class Employee1 {
	String name;
	double salary;
	double hra;
	double da;

	public Employee1(String name, double salary, double hra, double da) {
		this.name = name;
		this.salary = salary;
		this.hra = hra;
		this.da = da;

	}

	public double display() {
		double gros_sal = salary + hra + da;
		return gros_sal;

	}

	public static void main(String[] args) {
		Employee1 e = new Employee1("ajay", 50000, 1000, 2000);
		System.out.println(e.display());
		// TODO Auto-generated method stub

	}

}
