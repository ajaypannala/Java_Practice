package Practice1;

import java.util.HashSet;
import java.util.Set;

public class LogestSubString {
	public static int Longest(String s) {
		int left=0;int maxLength=0;
		Set<Character> set=new HashSet<>();
		for(int i=0;i<s.length();i++) {
			char c=s.charAt(i);
			while(set.contains(c)) {
				set.remove(s.charAt(left));
				left++;
			}
			set.add(c);
			maxLength=Math.max(maxLength, i-left+1);
			
		}
		return maxLength;
	}

	public static void main(String[] args) {
		String s="HelloWorld";
		System.out.println(Longest(s));
		// TODO Auto-generated method stub

	}

}
