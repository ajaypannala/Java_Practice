package Practice1;

public class Matrix {
	public void Zero(int[][] arr){
		int m=arr.length;
		int n=arr[0].length;
		boolean[]arr1=new boolean[m];
		boolean[] arr2=new boolean[n];
		for(int i=0;i<m;i++) {
			for(int j=0;j<n;j++) {
				if(arr[i][j]==0) {
					arr1[i]=true;
					arr2[j]=true;
				}
			}
		}

		for(int i=0;i<m;i++) {
			for(int j=0;j<n;j++) {
				if(arr1[i]||arr2[j]) {
					arr[i][j]=0;
				}
					
				}
			}
	}

	public static void main(String[] args) {
		int[][] arr= {{1,2,3},{1,0,2},{1,2,3}};
		Matrix m=new Matrix();
		m.Zero(arr);
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr[0].length;j++) {
				System.out.print(arr[i][j]+" ");
			}
			System.out.println();
		}
		
		// TODO Auto-generated method stub

	}

}
