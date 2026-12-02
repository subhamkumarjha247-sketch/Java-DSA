package Java_16_Linked_List;

public class LinkedList_04_DIsplay_using_recursion {

    static class Node{
        int val;
        Node next;
        Node(int val){
            this.val=val;
        }
    }

    static void Display(Node head) {
        if (head==null){
            return;
        }
        Node temp = head;
        System.out.print(temp.val+" ");

        Display(temp.next);
        System.out.println();
        System.out.print(temp.val+" ");
    }

    static void main(String[] args) {
        Node a=new Node(10);
        Node b=new Node(20);
        Node c=new Node(30);
        Node d=new Node(40);
        Node e=new Node(50);

        a.next=b;
        b.next=c;
        c.next=d;
        d.next=e;

        Display(a);
    }
}
