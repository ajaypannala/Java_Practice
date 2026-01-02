package String;

public class Occurance {

	public static void main(String[] args) {
		String s="Vikramadithya";
		int n=s.length();
		int count=0;
		for(int i=0;i<n;i++) {
			 char ch=s.charAt(i);
			if(ch=='a') {
				count++;
			}
		
			
		}
		System.out.println(count);
		// TODO Auto-generated method stub

	}
}
