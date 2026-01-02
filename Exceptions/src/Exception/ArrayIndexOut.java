package Exception;

public class ArrayIndexOut {

	public static void main(String[] args) {
		int [] arr= {8,2,9,7,8};
		System.out.println(arr[0]);
		System.out.println(arr[4]);
		try {
		System.out.println(arr[6]);
		}
		catch(ArrayIndexOutOfBoundsException e) {
			System.out.println("Exception");
			
		}
		// TODO Auto-generated method stub

	}

}
