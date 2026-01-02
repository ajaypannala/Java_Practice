package Pack1;

import java.util.Scanner;

public class JuggedArray {

	public static void main(String[] args) {
		/*int [][] arr= {{1,2,3,4},{5,6},{7,8,9}};
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr[i].length;j++) {
				System.out.print(arr[i][j]+" ");
				
		 	}
			System.out.println();
		}*/
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter no of rows:");
		int rows = sc.nextInt();
		System.out.println("Enter no of colomns:");
		int cols=sc.nextInt();
		int [][]arr = new int[rows][cols];
		for(int i=0;i<rows;i++) {
			for(int j=0;j<cols;j++) {
				arr[i][j]=sc.nextInt();
			}
			
		}
		for(int i=0;i<rows;i++) {
			for(int j=0;j<cols;j++) {
				System.out.print(arr[i][j]+" ");
			}
			System.out.println();
		}
		// TODO Auto-generated method stub

	}

}