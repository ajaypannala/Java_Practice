package Pack1;

public class StringArray {

	public static void main(String[] args) {
		String [] arr = new String[7];
		arr[0]= "banana";
		arr[1]= "apple";
		arr[2]="mango";
		arr[3]= "graps";
		arr[4]="Straberry";
		arr[5]= "pine apple";
		arr[6]="gauva";
		//for(int i=0; i<arr.length;i++) 
		for(String f : arr){
			System.out.println(f);
		}
		
		// TODO Auto-generated method stub

	}

}
