package Pack1;
import java.util.Arrays;

public class Duplicate {
	public static void main(String[] args) {
		int[] arr = {1,2,2,3,3,4,5};
		int n = arr.length;
		int k = 0;
	if(n > 0) {
		for(int i = 1; i <= n; i++) {
			if(arr[i] != arr[k-1]) {
				arr[k] = arr[i];
				k++;
			}
		}
	}
	}
}

		
	
		// TODO Auto-generated method stub


