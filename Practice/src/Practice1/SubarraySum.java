package Practice1;

public class SubarraySum {
	public static int Sub(int[] arr) {
		int cSum=arr[0];
		int mSum=arr[0];
		for(int i=1;i<arr.length;i++) {
			cSum =Math.max(arr[i], cSum+arr[i]);
			mSum=Math.max(mSum, cSum);
		}
		return mSum;
		
	}

	public static void main(String[] args) {
		int[] arr= {-2,1,-3,4,-1,2,1,-5,4};
		System.out.println(Sub(arr));
		// TODO Auto-generated method stub

	}

}
