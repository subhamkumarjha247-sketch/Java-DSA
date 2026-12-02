package Java_16_Linked_List;

import java.util.Scanner;


public class LinkedList_03_Display_linked_list {

    static class Node{
        int val;
        Node next;
        Node(int val){
            this.val=val;
        }
    }

    static void DisplayList(Node head) {
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.val+" ");
            temp=temp.next;
        }

            //  OR
//        for (temp = head; temp!=null;temp=temp.next){
//            System.out.print(temp.val+" ");
//        }
    }


    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Node a=new Node(sc.nextInt());
        Node b=new Node(20);
        Node c=new Node(30);
        Node d=new Node(40);
        Node e=new Node(50);

        a.next=b;
        b.next=c;
        c.next=d;
        d.next=e;
//        e.next=null;

        DisplayList(a);

    }
}
