class RemoveDuplicatesShortedLinkedList {
    public ListNode deleteDuplicates(ListNode head) {
        
       List<Integer> l=new ArrayList<>();

        

        ListNode tp=head;

        ListNode res=head;

        ListNode k=null;
        
        
int c=0;

if(head==null){
    return null;
}
        while(tp!=null){
            if(!l.contains(tp.val)){
                l.add(tp.val);
                if(c==0){
                    tp=tp.next;
                    c++;
                    continue;
                }
                head.next=tp;
                head=head.next;
            }

            tp=tp.next;
        }

       if(head.next!=null){
        head.next=null;
       }

return res;
        
    }
}