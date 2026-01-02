package Practice1;

public class CompressString {
	public static String Commpress(String s) {
		int n=s.length();
		StringBuffer sb=new StringBuffer();
		for(int i=0;i<n;i++) {
			int count=1;
			while(i<n-1&&s.charAt(i)==s.charAt(i+1)) {
				i++;
				count++;
			}
			sb.append(s.charAt(i));
			sb.append(count);
			
		}
		return sb.toString();
	}

	public static void main(String[] args) {
		String s="aaabbc";
		System.out.println(Commpress(s));
		// TODO Auto-generated method stub

	}

}
