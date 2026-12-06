 package LinkedList;
 class ListNode {
      int val;
      ListNode next;
      ListNode() {}
      ListNode(int val) { this.val = val; }
      ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 }

public class RemoveFromEnd {
    public Node removeNthFromEnd(Node head, int n) {
         
        
        Node b4 = new Node(0);

        b4.next = head;

        Node fast = b4;
        Node slow = b4;

      for(int i=0;i<=n;i++){
        fast = fast.next;
      }
      while(fast!=null){
        slow= slow.next;
        fast = fast.next;
      }

      slow.next = slow.next.next;
      return b4.next;

     }
}