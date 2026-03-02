package linklist;

public class createlink {
    public static void main(String ars[]){
        Node head = new Node(10);
        Node second = new Node(20);
        Node third = new Node(30);
        Node forth = new Node(40);
        head.next= second;
        second.next= third;
        third.next=forth;

        Node temp = head;

        while(temp!=null)
        {
            System.out.println(temp.data);
            temp = temp.next;
        }


    }
    
   
}
 class Node{
          int data;      
    Node next;
    
    Node(int data){
                this.data = data;
              this.next = null;


    }
}

