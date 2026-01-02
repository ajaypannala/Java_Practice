package Pack1;

public class SecondHighest {

	public static void main(String[] args) {
		int [] arr = {15,8,19,35,25,16,2,60};
		int min=0;
		int temp=0;
		for(int i=0;i<arr.length;i++) {
			min=i;
			for(int j=i+1;j<arr.length;j++) {
				if(arr[j]<arr[min]) {
					min = j;
				}
			}
				
			temp = arr[i];
			arr[i] =arr[min];
			arr[min] = temp;
		}
		for(int i=0;i<arr.length;i++) {
			System.out.println(arr[i]);
		}
		
		
		// TODO Auto-generated method stub

	}

}
