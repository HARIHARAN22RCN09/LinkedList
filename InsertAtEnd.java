package LinkedList;

 class Node{
    int data;
    Node next;
    Node(int data){
        this.data = data;
        this.next = null;
    }
}
public class InsertAtEnd {

    public static void insertEnd(Node head){
        
		Node newNode  = new Node(12);
		Node current = head;

        while(current.next!=null){
            current = current.next;
        }
	   
        current.next= newNode;
    }
    
}
