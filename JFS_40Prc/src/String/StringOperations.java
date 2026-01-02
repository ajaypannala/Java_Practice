package String;

public class StringOperations {

	public static void main(String[] args) {
		String s="HYDERABAD";
		//System.out.println(s.toUpperCase());
		//System.out.println(s.toLowerCase());
		//System.out.println(s.concat("CITY"));
		//System.out.println(s.charAt(5));
		System.out.println(s.contains("B"));
		System.out.println(s.indexOf("H"));
		System.out.println(s.lastIndexOf("D"));
		System.out.println(s.length());
		System.out.println(s.isEmpty());
		System.out.println(s.replace("H","K"));
		System.out.println(s.substring(0,8));
		StringBuffer s1=new StringBuffer("Delhi");
		System.out.println(s1.reverse());
		System.out.println(s1.append("hello"));
		s1.insert(1,"A");
		
		
		

	}

}
