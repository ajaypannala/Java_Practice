package Practice1;

public class LinkedListadd {
	      static class Node{
	    int data;
	    Node next;
	     Node(int data) {
	    this.data=data;
	    this.next=null;

	 }
	    
	  }
	 
	 
	class Solution {
	    public Node addTwoNumbers(Node l1, Node l2) {
	        

	        Node dummy = new Node(0);
	        Node temp = dummy;
	        int carry = 0;

	        while (l1 != null || l2 != null || carry != 0) {

	            int sum = carry;

	            if (l1 != null) {
	                sum += l1.data;
	                l1 = l1.next;
	            }

	            if (l2 != null) {
	                sum += l2.data;
	                l2 = l2.next;
	            }

	            carry = sum / 10;
	            temp.next = new Node(sum % 10);
	            temp = temp.next;
	        }

	        return dummy.next;
	    }
	}
	  }
	  public static void main(String args[]) {
		  LinkedListadd add=new LinkedListadd();
		  Node l1 = new Node(2);
	        l1.next = new Node(4);
	        l1.next.next = new Node(3);

	        // l2 = [5,6,4]
	        Node l2 = new Node(5);
	        l2.next = new Node(6);
	        l2.next.next = new Node(4);

	        Node result=addTwoNumbers(l1,l2);
		 
	  }
}

	        
	    



