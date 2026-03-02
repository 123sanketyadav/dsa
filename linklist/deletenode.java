package linklist;
public class deletenode {
    public static void main(String args[]){
        ListNode a = new ListNode(10);
         ListNode b = new ListNode(20);
          ListNode c = new ListNode(30);
                a.next=b;
                b.next=c;
                ListNode head = a;
                head = head.next.next;
                ListNode curr= head;
                while(curr!=null){
                    System.out.print(curr.value);
                   curr =  curr.next;
                }


    }
    
}
class ListNode{
    int value;
     ListNode next;
     ListNode(int value){
        this.value=value;
        this.next=null;
     }
}

