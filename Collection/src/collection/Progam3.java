package collection;

import java.util.LinkedList;

public class Progam3 {

	public static void main(String[] args) {
		LinkedList<Integer> link=new LinkedList<>();
		link.add(10);
		link.push(20);
		link.add(50);
		link.add(90);
		link.add(50);
		
		
		System.out.println(link.contains(10));
		System.out.println(link.clone());
		System.out.println(link.contains(20));
		System.out.println(link.hashCode());
		System.out.println(link.peek());
		System.out.println(link.poll());
		System.out.println(link.pop());
		System.out.println(link.removeFirstOccurrence(50));
		System.out.println(link);
		for(int n:link) {
			System.out.println(n);
		}
		// TODO Auto-generated method stub

	}

}
