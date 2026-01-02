package Practice1;

public class SlidingWindow {
	public static int Sliding(int[] arr,int k) {
		int cSum=0;
		int mSum=Integer.MIN_VALUE;
		for(int i=0;i<k;i++) {
			cSum+=arr[i];
			
		}
		for(int i=k;i<arr.length;i++) {
			cSum=cSum-arr[i-k]+arr[i];
			mSum =Math.max(cSum,mSum);
			
		}
		return mSum;
	}

	public static void main(String[] args) {
		int[] arr= {1,2,3,4,5,6,7,8,9};
		int k=3;
	System.out.println(Sliding(arr,k));
		
		// TODO Auto-generated method stub

	}

}
