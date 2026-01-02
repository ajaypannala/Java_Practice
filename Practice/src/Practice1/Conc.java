package Practice1;

public class Conc {

	public static void main(String[] args) {
		String s="aabbbbc";
		int n=s.length();
		int count=1;
		StringBuilder sb=new StringBuilder();
		for(int i=1;i<n;i++) {
			
			if(i<n-1&&s.charAt(i)==s.charAt(i-1)) {
				i++;
				count++;
			}
			sb.append(s.charAt(i));
			sb.append(count);
		}
		System.out.println(sb);
	}
}
			
		
		
		
		// TODO Auto-generated method stub


