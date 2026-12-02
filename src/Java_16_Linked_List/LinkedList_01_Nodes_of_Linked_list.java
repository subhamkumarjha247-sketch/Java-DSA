package Java_16_Linked_List;

public class LinkedList_01_Nodes_of_Linked_list {

    static class Node{
        int val;
        Node next;

    }

    static void main(String[] args) {
            //  CREACTING A NODE
        Node a = new Node();
            a.val=10;

        Node b = new Node();
            b.val=20;
        Node c = new Node();
            c.val=30;
        Node d = new Node();
            d.val=40;
        Node e = new Node();
            e.val=50;

        Node f = new Node();
            f.val=60;

            //  CONNECT NODE  (LINK NODE)
        a.next=b;
        b.next=c;
        c.next=d;
        d.next=e;
        e.next=f;

        System.out.println(c);
        System.out.println(b.next);
        System.out.println(a.next.next);
    }
}
