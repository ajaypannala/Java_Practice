package Encapsulation;

public class AJ {
	String name="kl";
	int age=10;
	public void details(String name,int age){
		name=name;
		age=age;
	}

}
 class Employee extends AJ{
		// TODO Auto-generated constructor stub
	
	int E_id=9550;
	 double salary=10000;
	 public void display() {
		 System.out.println(E_id);
		 System.out.println(salary);
		 System.out.println(super.name);
		 System.out.println(super.age);
	 }
 }
