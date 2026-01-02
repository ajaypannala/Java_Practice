package collection;

import java.util.ArrayList;
import java.util.Iterator;

public class Program2 {

	public static void main(String[] args) {
		ArrayList<Integer> list =new ArrayList<>();
		list.add(87);
		list.add(10);
		list.add(20);
		list.add(null);
		list.add(100);
		list.add(87);
		System.out.println(list);
		System.out.println(list.contains(10));
		System.out.println(list.contains(1000));
		System.out.println(list.isEmpty());
		System.out.println(list.indexOf(20));
		System.out.println(list.lastIndexOf(87));
		System.out.println(list.size());
		System.out.println(list.get(0));
		System.out.println(list.remove(1));
		System.out.println(list);
		Iterator<Integer>i=list.iterator();
		while(i.hasNext()) {
			System.out.println(i.next());
		}
		// TODO Auto-generated method stub

	}

}
