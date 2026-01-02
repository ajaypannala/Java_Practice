package pack3;

public class Person {
	String name="ajay";
	int age=10;

}
 class Employee extends Person{
	 int E_id=9550;
	 double salary=10000;
	 public void display() {
		 System.out.println(E_id);
		 System.out.println(salary);
		 System.out.println(super.name);
		 System.out.println(super.age);
	 }
	
}
 class Main{
	 public static void main(String args[]) {
		 Employee e=new Employee();
		 e.display();
	 }
 }
