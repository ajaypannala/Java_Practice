package collection;
import java.util.*;

public class Palindrom {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the String: ");
		String s=sc.nextLine();
		Stack<Character> stack=new Stack<>();
		for(Character c:s.toCharArray()) {
			stack.push(c);
		}
		StringBuilder sb=new StringBuilder();
		while(!stack.isEmpty()) {
			sb.append(stack.pop());
		}
		if(s.equals(sb.toString())) {
			System.out.println("True");
		}else {
			System.out.println("False");
		}
		
		
		// TODO Auto-generated method stub

	}

}
