package linklist;

public class middle {
    public static void main(String args[]){
        Node a = new Node(10);
        Node b = new Node(10);
        Node c = new Node(20);
        Node d = new Node(40);
        a.next=b;
        b.next=c;
        c.next=d;
        Node head = a;
        int key =20;
        Node prev= null;
        Node curr = head;
        while(curr!=null){
            if(curr.value= key){
                prev.next= curr.next;
                break;
            }
            
            System.out.print(curr.value);
            curr= curr.next;
        }

    }
    
}
class Node{
    int value;
    Node next;
    Node(int value){
        this.value=value;
        this.next=null;
     }
}
