package pack1;

public class Mobile {
	int id;
	String name;
	double price;
	 Mobile(int id,String name,double price) {
		this.id=id;
		this.name=name;
		this.price=price;
	}
	 Mobile(Mobile t) {
		this.id=t.id;
		this.name=t.name;
		this.price=t.price;
		
		
	}
	 void display() {
		 System.out.println(id+" "+name+" "+price);
	 }

	public static void main(String[] args) {
		Mobile m=new Mobile(1,"oppo",100000);
		Mobile m2=new Mobile(m);
	   m.display();
	   m2.display();		// TODO Auto-generated method stub

	}

}
