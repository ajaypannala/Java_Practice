package Examples;

public class Student {
	static String Student_name="ajay";
	static int RollNo=1234;
	static int marks=80;
	static public void display() {
		System.out.println(Student_name+" "+RollNo+" "+ marks);
	}
	

	public static void main(String[] args) {
		Student s=new Student();
		s.display();
		System.out.println(Student_name+" "+RollNo+" "+marks);
		
		// TODO Auto-generated method stub

	}

}
