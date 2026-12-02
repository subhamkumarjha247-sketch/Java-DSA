package Java_16_Linked_List;



public class LinkedList_02_Noddes_of_Linked_List_02 {

    static class Node{
        int val;
        Node next;
        Node(int val){
            this.val=val;
        }
    }

    static void main(String[] args) {
        Node a = new Node(10);
        Node b = new Node(20);
        Node c = new Node(30);
        Node d = new Node(40);
        Node e = new Node(50);

        a.next=b;
        b.next=c;
        c.next=d;
        d.next=e;

        System.out.println(d.val);
        System.out.println(c.next.val);
        System.out.println(b.next.next.val);
        System.out.println(a.next.next.next.val);
    }
}
