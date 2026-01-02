package String;
import java.util.*;

public class MinimizeOccurance {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String s=sc.nextLine().toLowerCase();
		int countA=0;
		int countB=0;
		int countC=0;
		String s2="";
		char[] s1=s.toCharArray();
	for(char c:s1) {
		if(c=='a') 
			countA++;
		else if(c=='b') 
			countB++;
		else
			countC++;
	}
	StringBuilder sb=new StringBuilder();
	for(char c:s1) {
		if(c=='a') 
			s2+=c+""+countA++;
			
		else if(c=='b') 
			s2+=c+""+countB;
		else 
			s2+=c+""+countC;
		
	}
	Set<String> A=new HashSet<>();
	A.add(s2);
	System.out.println(A);
		
	}
	
		
		// TODO Auto-generated method stub

	}


