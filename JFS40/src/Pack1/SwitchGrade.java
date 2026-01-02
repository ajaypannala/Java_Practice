package Pack1;
import java.util.Scanner;

public class SwitchGrade {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter num:");
		int marks = sc.nextInt();
		int Grade;
		if(marks >= 90 && marks <=100) {
			Grade = 1;
		}
		else if(marks >= 70 && marks <= 90) {
			Grade = 2;
		}
		else if(marks >= 50 && marks <= 70) {
			Grade = 3;
		}
		else if(marks >= 30 && marks <=50) {
			Grade = 4;
			
		}
		else {
		     Grade = 0;
		}
		switch(Grade){
		case 1:{
			System.out.println("Grade A");
			break;
		}
		case 2:{
			System.out.println("Grade B");
			break;
		}
		case 3:{
			System.out.println("Grade C");
			break;
		}
		case 4:{
			System.out.println("Grade D");
			break;
		}
		default:
			System.out.println("fail");
	}
}
}