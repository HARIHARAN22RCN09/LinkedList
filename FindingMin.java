package LinkedList;

public class FindingMin {
    public static int minNode(Node head){
		   
		   if(head == null){
		    throw new IllegalArgumentException("List is Empty");
		   }
		   
		   Node current = head;
		   int min = current.data;
		   current = current.next;
		   while(current!=null){
		     if(min>current.data){
			      min = current.data;
			 }
			 current = current.next;
		   }// while
		   
		   return min;
		  }// method
}
