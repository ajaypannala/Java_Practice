package collection;

import java.util.ArrayDeque;
import java.util.Deque;

public class ArrayDe {

	public static void main(String[] args) {
		Deque<Integer> d=new ArrayDeque<>();
		d.push(10);
		d.push(20);
		d.push(30);
		d.push(40);
		d.push(50);
		d.push(20);
		d.add(60);
		System.out.println(d);
		System.out.println(d.contains(10));
		System.out.println(d.containsAll(d));
		System.out.println(d.isEmpty());
		System.out.println(d.offer(20));
		System.out.println(d.remove(40));
		System.out.println(d.pop());
		System.out.println(d.size());
		System.out.println(d.peek());
		System.out.println(d.getFirst());
		System.out.println(d);
		// TODO Auto-generated method stub

	}

}
