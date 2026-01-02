package Pack1;

public class bubble {

	public static void main(String[] args) {
		int [] arr = {40,70,20,30,50};
		int temp;
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr.length-1;j++) {
				if(arr[j] > arr[j+1]) {
					temp = arr[j];
					arr[j]= arr[j+1];
					arr[j+1] =temp;
				}
				
			}
			
		}
		for(int i=0;i<arr.length;i++) {
			System.out.print(arr[i]+" ");
		}
		System.out.println(arr[arr.length-2]);
	
		// TODO Auto-generated method stub

	}

}
