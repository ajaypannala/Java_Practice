package collection;

import java.util.ArrayList;
import java.util.HashMap;

public class EmployeeManagement {
	int id;
	String name;
	String dept;
	EmployeeManagement(int id,String name,String dept){
		this.id=id;
		this.name=name;
		this.dept=dept;
		
	}
	public String toString() {
		return "EmployeeManagement [id="+id+",name="+name+",dept="+dept+"]";
	}

	public static void main(String[] args) {
		ArrayList<EmployeeManagement> em=new ArrayList<>();
		em.add(new EmployeeManagement(101,"Ajay","IT"));
		em.add(new EmployeeManagement(102,"uday","IT"));
		em.add(new EmployeeManagement(103,"shiva","IT"));
		for(EmployeeManagement e:em) {
			System.out.println(e);
		}
		
		
		
		
		// TODO Auto-generated method stub
 
	}

}
