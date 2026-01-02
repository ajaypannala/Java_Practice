package Practice1;
import java.util.*;

public class ValidParathesis {
	public static boolean valid(String s) {
		Stack<Character> stack=new Stack<>();
		for(char c:s.toCharArray()) {
			if(c=='('||c=='{') {
				stack.push(c);
			}
			else if(c==')'||c=='}') {
				if(stack.isEmpty()) {
					return false;
				}
				char top=stack.pop();
				if((c==')'&&top!='(')||(c=='}'&&top!='{')){
					return false;
					
				}
			}
		}
		return stack.isEmpty();
	}

	public static void main(String[] args) {
	String S="({})}";	
	System.out.println(valid(S));
	}
}
		