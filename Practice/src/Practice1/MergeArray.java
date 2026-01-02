package Practice1;

import java.util.Arrays;

public class MergeArray {

	public static void main(String[] args) {
		double median=0;
		int[] arr1= {1,3};
		int [] arr2= {2};
		int [] merge=new int[arr1.length+arr2.length];
		int n=merge.length;
		for(int i=0;i<arr1.length;i++) {
			merge[i]=arr1[i];
		}
		for(int i=0;i<arr2.length;i++) {
			merge[arr1.length+i]=arr2[i];
		}
		Arrays.sort(merge);
		if(n%2==0) {
		median =(merge[n/2]+merge[n/2]-1)/2.0;}
		else
			median = merge[n/2];
		System.out.println(median);
		System.out.println(Arrays.toString(merge));
		// TODO Auto-generated method stub

	}

}
