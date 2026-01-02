package collection;

import java.util.ArrayList;

public class LibraryDriver {

	public static void main(String[] args) {
		ArrayList<LibrarySystem> list=new ArrayList<>();
		list.add(new LibrarySystem("Java","j",1002));
		list.add(new LibrarySystem("Python","p",1003));
		list.add(new LibrarySystem("js","s",1004));
		for(LibrarySystem l:list) {
			System.out.println(l);
		}
		
		// TODO Auto-generated method stub

	}

}
