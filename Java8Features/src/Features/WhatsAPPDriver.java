package Features;

public class WhatsAPPDriver {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WhatsApp w=new WhatsApp() {
			public void calling() {
				System.out.println("Good Moring, without lamda expression");
			}
		};
		//lamda Expression
		w.calling();
		WhatsApp A=()->System.out.println("with lamda expression");
		A.calling();

	}

}
//create a fuctional interface by the name addition method add try to add two nums
