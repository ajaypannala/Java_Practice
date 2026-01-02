package Pack1;

public class BubbleSort {

	public static void main(String[] args) {
		int [] arr = {2,4,6,1,3};
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr.length-1;j++) {
				if(arr[i]>arr[j+1]) {
					int temp = arr[i];
					arr[i] = arr[j+1];
					arr[j+1]=temp;
				}
			}

		
		}
		for(int i=0;i<arr.length;i++) {
			System.out.print(arr[i]+" ");
		}
		// TODO Auto-generated method stub

	}

}
