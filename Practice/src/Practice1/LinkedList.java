package Practice1;

public class LinkedList {
	static class Node{
		int data;
		Node next;
	
	Node(int data){
		this.data=data;
		this.next=null;
	}
	
	}
	
		// TODO Auto-generated method stu
Node head;
	public void InsetAtBeggining(int data) {
		Node newNode=new Node(data);
		newNode.next=head;
		head=newNode;
		// TODO Auto-generated method stub
		
	}
	public void display() {
		Node temp=head;
		while(temp!=null) {
			System.out.print(temp.data+"-> ");
			temp=temp.next;
		}
		
	}
	public void InsertedAtEnd(int data) {
		Node newNode=new Node(data);
		Node temp=head;
		if(temp==null) {
			head=newNode;
			return;
		}
		while(temp.next!=null) {
			temp=temp.next;
		}
		temp.next=newNode;
		
	}
	public void InsertedAtPosition(int data,int index) {
		Node newNode=new Node(data);
		if(index==1) {
			newNode.next=head;
			head=newNode;
		}
		Node temp=head;
		for(int i=0;i<index-1;i++) {
			
				temp=temp.next;
				
		}
		if(temp!=null) {
			newNode.next=temp.next;
			temp.next=newNode;
			
		}
	}
		// TODO Auto-generated method stub
		
	
	public static void main(String[] args) {
		LinkedList list=new LinkedList();
		list.InsetAtBeggining(10);
		list.InsetAtBeggining(20);
		list.InsetAtBeggining(30);
		list.InsertedAtEnd(40);
		list.InsertedAtPosition(50, 2);
		list.display();

}
}
