package collection;

import java.util.LinkedList;
import java.util.Scanner;

public class ReverseLinkedList {

	public static void main(String[] args) {
		try (Scanner sc = new Scanner(System.in)) {
			int n=sc.nextInt();
			LinkedList<String> list=new LinkedList<>();
			for(int i=0;i<n;i++) {
				list.add(sc.nextLine());
			}
			for(int i=list.size()-1;i>=0;i--) {
				System.out.print(list.get(i)+" ");
			}
		}
		
		
		
		// TODO Auto-generated method stub

	}

}
