package Practice1;

import java.util.HashSet;
import java.util.Set;

public class LongString {
	public static int Long(int[] arr) {
		int l=0; int mlen=0;
		Set<Integer> s=new HashSet<>();
		
		for(int i=0;i<arr.length;i++) {
			if(s.contains(i)) {
				s.remove(i);
				l++;
			}
			s.add(i);
			mlen=Math.max(mlen, i-l+1);
			
		}
		return mlen;
	}

	public static void main(String[] args) {
		int[] arr= {1,2,2,3,3,4,5};
		System.out.println(Long(arr));
		// TODO Auto-generated method stub

	}

}
