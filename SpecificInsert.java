package LinkedList;

public class SpecificInsert {
           public static void insertSpecific(Node head, int position, Node newNode){
           Node cur = head;
          Node c = head;
          int length =0; 
          while (c!=null){
           length++;
           c=c.next;
         
           }
		   if(position==1){
			   
			   newNode.next = head;
			   head = newNode;
		   }
		  else if(position>1&&position<=length){
		   Node nu = head.next;
	   for(int i = 1; i< position-1;i++){
		   cur = cur.next;
		    nu = cur.next;
	   }
           }   
           else{
              c.next = newNode;
           }
        }

    }

