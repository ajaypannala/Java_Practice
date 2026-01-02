package Practice1;

public class PeakEliment {
	public static int Peak(int[] arr) {
		int n=arr.length;
		int low=0,high=n-1;
		while(low<high) {
			int mid=low+(high-low)/2;
			if(arr[mid]<arr[mid+1]) {
				low=mid+1;
			}else {
				high=mid;
			}
		}
		return low;
	}

	public static void main(String[] args) {
		int[] arr= {1,2,3,5,1};
		int a=Peak(arr);
		System.out.println(a);
		System.out.println(arr[a]);
		// TODO Auto-generated method stub

	}

}
