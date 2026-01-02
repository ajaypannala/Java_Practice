package collection;

import java.util.Vector;

public class Program5 {
	public static void main(String[] args) {
		Vector<Integer>v=new Vector<>();
		v.add(20);
		v.add(30);
		v.add(40);
		v.add(50);
		v.add(60);
		v.add(20);
		v.add(null);
		v.add(0);
		v.set(0, 100);
		System.out.println(v.capacity());
		System.out.println(v.contains(10));
		System.out.println(v.isEmpty());
		System.out.println(v.indexOf(20));
		System.out.println(v.size());
		System.out.println(v.remove(null));
		System.out.println(v.get(0));
		for(int num:v) {
			System.out.println(num);
		}
		// TODO Auto-generated method stub

	}

}
