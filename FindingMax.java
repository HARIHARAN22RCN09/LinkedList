package LinkedList;

public class FindingMax {
    public static int maxNode(Node head){
		   
		   if(head == null){
		    throw new IllegalArgumentException("List is Empty");
		   }
		   
		   Node current = head;
		   int max = current.data;
		   current = current.next;
		   while(current!=null){
		     if(max<current.data){
			      max = current.data;
			 }
			 current = current.next;
		   }// while
		   
		   return max;
		  }// method
}
