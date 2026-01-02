package Practice1;

import java.util.HashMap;

public class Hashmap {

	public static void main(String[] args) {
		String arr= "abcabcd";
		HashMap<Character,Integer> map=new HashMap<>();
		for(char n:arr.toCharArray()) {
			map.put(n,map.getOrDefault(n,0)+1);
			
		}
		for(char n:arr.toCharArray()) {
			if(map.get(n)==1) {
				System.out.println(n);
				
			}
		}
		System.out.println("8");
		
		// TODO Auto-generated method stub

	}

}
