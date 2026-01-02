package Practice1;

public class SumofArray {
	    public static int Fristnum(int[] arr){
	        int n = arr.length;
	   	int sum = n*(n+1)/2;
	        return sum;
	  

	    }
	    public static void main(String args[]){
	        int[] arr = {1,2,3,4,5};
	        System.out.println(Fristnum(arr));
	       
			System.out.println(arr[4]);
	    }
	}


