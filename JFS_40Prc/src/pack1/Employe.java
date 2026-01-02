package pack1;

public class Employe {
	int e_id=1900;
	String e_name="raju";
	double e_salary=100000.0;
	public Employe() {
		System.out.println("From Const1");
	}
	public Employe(int id,String name) {
		this.e_id=e_id;
		this.e_name=e_name;
		System.out.println("From const2");
	}
	public Employe(String name,double e_salary) {
		this.e_name=e_name;
		this.e_salary=e_salary;
		System.out.println("From canst3");
	}

	public static void main(String[] args) {
		Employe st=new Employe();
		Employe st1=new Employe(456,"raju");
		Employe st2=new Employe("raju",100000);
		
		// TODO Auto-generated method stub

	}

}
