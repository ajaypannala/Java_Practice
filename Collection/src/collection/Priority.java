package collection;

import java.util.PriorityQueue;

public class Priority {

	public static void main(String[] args) {
		PriorityQueue<Integer> p=new PriorityQueue<>();
		p.add(20);
		p.add(30);
		p.add(40);
		p.add(40);
		p.add(60);
		p.add(50);
		System.out.println(p);
		System.out.println(p.contains(20));
		System.out.println(p.isEmpty());
		System.out.println(p.remove());
		System.out.println(p.size());
		System.out.println(p.peek());
		System.out.println(p.poll());
		System.out.println(p.toArray());
		System.out.println(p);
		// TODO Auto-generated method stub

	}

}
