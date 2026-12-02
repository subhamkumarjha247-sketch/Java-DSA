package Java_16_Linked_List;

public class LinkedList_05_Getting_value_of_any_index_in_Linkedlist {

    static class Node{
        int val;
        Node next;
        Node(int val ){
            this.val=val;
        }
    }



    static void main(String[] args) {
        Node a=new Node(10);
        Node b=new Node(20);
        Node c=new Node(30);
        Node d =new Node(40);
        Node e=new Node(50);

        a.next=b;
        b.next=c;
        c.next=d;
        d.next=e;

        get(a,3);
    }

    static void get(Node head, int idx) {
        Node temp=head;
        for (int i=1;i<=idx;i++){
            temp=temp.next;
        }
        System.out.println(temp.val);
    }
}
