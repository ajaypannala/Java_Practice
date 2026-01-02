package collection;

import java.util.ArrayList;

public class Fooditems {

	public static void main(String[] args) {
		ArrayList<String> list=new ArrayList<>();
		list.add("Biryani");
		list.add("Chicken");
		list.add("Fizza");
		list.add("mutton");
		list.add("vada");
		list.add("Dosa");
		list.add("Idly");
		list.add("chapathi");
		list.add("Rice");
		list.add("burgur");
		System.out.println(list );
		ArrayList<String> list1=new ArrayList<>();
		list1.add("Hello");
		list.add("Hi");
		
		list.addAll(list1);
		System.out.println(list);
		System.out.println(list.containsAll(list1));
		System.out.println(list.removeAll(list1));
		System.out.println(list.add("hiii"));
		// TODO Auto-generated method stub

	}

}
