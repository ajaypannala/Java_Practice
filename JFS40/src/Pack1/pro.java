package Pack1;

public class pro {

	public static void main(String[] args) {
		int[] arr= {1,2,3,3,4,4,5};
		int j=0;
		for(int i=0;i<arr.length-1;i++) {
			if(arr[i] !=arr[i+1]) {
				arr[j++] = arr[i];
				
				
			}
		}
		arr[j++]=arr[arr.length-1];
		for(int i=0;i<arr.length-2;i++){
			System.out.println(arr[i]);
			
			
		}
		// TODO Auto-generated method stub

	}

}
