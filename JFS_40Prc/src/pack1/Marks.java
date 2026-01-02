package pack1;

public class Marks {
	int roll_no;
	String name;
	int mark1;
	int mark2;
	int mark3;
	
	

	public static void main(String[] args) {
		Marks m=new Marks();
		m.roll_no=450;
		m.name="Ajay";
		m.mark1=40;
		m.mark2=60;
		m.mark3=80;
		int total = m.mark1+m.mark2+m.mark3;
	    System.out.println(total+m.name+m.roll_no);
		int avg = total/3;
		System.out.println(avg);
		
		// TODO Auto-generated method stub

	}

}
