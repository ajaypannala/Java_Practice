package Practice1;

import java.util.HashMap;

public class AnagramHash {

	public static void main(String[] args) {
		HashMap<Character,Integer> map=new HashMap<>();
		map.put('a', 1);
		map.put('b', 2);
		map.put('c', 3);
		if(!map.containsKey('a')) {
		System.out.println("hello");}
		else {
			System.out.println("hi");
		}

}
}