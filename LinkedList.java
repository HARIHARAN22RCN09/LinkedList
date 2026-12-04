package LinkedList;


    import java.util.Scanner;
public  class LinkedList{
	public static   void main(String [] args){
		Node first = new Node(10);
		Node  second = new Node(20);
		Node third = new Node(30);
	    Node four = new Node(40);
	    Node fifve = new Node(50);
		Node six = new Node(60);
		Node head = first;
		Node head1 = first;
		//Connectic node
		first.next = second;
		second.next = third;
		third.next = four;
		four.next = fifve;
		fifve.next = six;
		
          int length =0;
		
		Node current = first;
		while(current!=null){
			System.out.print(current.data+ " ");
			current = current.next;
			length++;
		}
		System.out.println("Head "+head.data);
		
		
		//Insert a new Node in to first position of an Node
		/*Node head= first;
		Node newNode  = new Node(12);
		Node current = newNode;
		newNode.next = head;
        head  =  newNode;		
		while(current!=null){
			System.out.print(current.data+ " ");
			current = current.next;
		}*/
		
		//Insert in to last position of an Node
		
		/*Node current = first;
		Node newNode = new Node(75);
		while(current.next!=null){
			current = current.next;
		}
		
		current.next = newNode;
	
		while(head!=null){
			System.out.print(head.data+ " ");
			head = head.next;
		}*/
		
		//Insert in specific position
		Scanner sc = new Scanner(System.in);
		Node cur = head;
		Node newNode = new Node(54);
		
		int key;
		    do{
				System.out.println("Enter the value;:");
				key = sc.nextInt();
				if(key==0||key>length+1){
					System.out.println("Enter teh valide position");
				}
			}
           while(key==0||key>length+1);
		   if(key==1){
			   
			   newNode.next = head;
			   head = newNode;
		   }
		  else if(key>1&&key<=length){
		   Node nu = first.next;
	   for(int i = 1; i< key-1;i++){
		   cur = cur.next;
		    nu = cur.next;
		   
		   
	   }
	   cur.next = newNode;
	   newNode.next = nu;
		   }
		   else{
			   Node g = first;
			   while(g.next!= null){
				   g = g.next;
			   }
			   g.next = newNode;
		   }
		Node t = head;
		while(t!=null){
			System.out.print(t.data+" ");
			t = t.next;
			
		}
		
	}
	
	
}

 class Node{
	
	Integer data;
	Node next;
	public Node(Integer data){
		this.data = data;
		this.next=null;
	}
}

