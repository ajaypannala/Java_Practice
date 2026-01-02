package Pack1;
import java.util.Scanner;

public class SitchCase {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("plz enter the button num:");
		int button = sc.nextInt();
		switch (button) {
		case 1:{
			System.out.println("hello");
			break;
			
		}
		case 2:{
			System.out.println("Namaste");
			break;
		}
		case 3:{
			System.out.println("Vanakkam");
			break;
		}
		default:{
			System.out.println("invalid button");
		}
		}
		// TODO Auto-generated method stub

	}

}
