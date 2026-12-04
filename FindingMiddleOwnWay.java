package LinkedList;

public class FindingMiddleOwnWay {
     public static boolean searchElement(Node head, int target){
		   if(head ==null){
			   throw new IllegalArgumentException();
		   }
		   Node current = head;
		   boolean exists = false;
		   while(current!=null){
			   if(target == current.data){
				   return true;
			   }
			   else{
			     current = current.next;	   
			   }
		   }
	     return exists;
	   }
}
