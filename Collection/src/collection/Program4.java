package collection;

import java.util.Stack;

public class Program4 {

	public static void main(String[] args) {
		Stack<Integer>s=new Stack<>();
		s.push(10);
		s.add(20);
		s.add(20);
		s.push(30);
		s.push(40);
		System.out.println(s);
		System.out.println(s.contains(20));
		System.out.println(s.empty());
		System.out.println(s.indexOf(30));
		System.out.println(s.pop());
		System.out.println(s.get(0));
		System.out.println(s.peek());
		System.out.println(s.set(2, 20));
		
		
		// TODO Auto-generated method stub

	}

}
