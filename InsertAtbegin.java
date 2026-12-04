package LinkedList;

class Node{
    int  data;
    Node next;
    public Node(int data){
        this.data = data;
        this.next = null;   
    }

}
public class InsertAtbegin {
     public static Node insertBegin(Node head){

		Node newNode  = new Node(12);
		
		newNode.next = head;
        head  =  newNode;		
		return head;
    }
    
}
