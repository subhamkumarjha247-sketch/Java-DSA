package Java_17_Circular_LL;

class Node{
    int val;
    Node next;
    Node(int val){
        this.val=val;
    }
}

public class Circular_LL_01 {

    static void display(Node head){
        if(head==null){
            System.out.println("empty list");
        }
        Node temp=head;
        while(temp.next!=head){
            System.out.print(temp.val+" ");
            temp=temp.next;
        }
        System.out.print(temp.val);
    }

    static Node reverse(Node head){
        if(head==null || head.next==head){
            return head;
        }
        Node temp=head;
        while(temp.next!=head){
            temp=temp.next;
        }
        temp.next=null;
        reverseList(head);
        head.next=temp;
        return temp;
    }
    static Node reverseList(Node head){
        Node curr=head;
        Node prev=null;
        Node frd=null;
        while(curr!=null){
            frd=curr.next;
            curr.next=prev;
            prev=curr;
            curr=frd;
        }
        return prev;
    }

    static Node deleteAthead(Node head){
        if(head==null || head.next==head){
            return null;
        }
        Node temp=head;
        while(temp.next!=head){
            temp=temp.next;
        }
        temp.next=head.next;
        head=head.next;
        return head;

    }

    static Node deleteAttail(Node head){
        if(head==null || head.next==head){
            return null;
        }
        Node temp=head;
        while(temp.next.next!=head){
            temp=temp.next;
        }
        temp.next=head;
        return head;
    }

    static Node deleteAtpos(Node head, int pos){
        if(head==null || pos<1){
            return head;
        }
        if(pos==1){
            return deleteAthead(head);
        }
        Node temp=head;
        for (int i=1;i<=pos-1;i++){
            if(temp.next==head){
                return head;
            }
            temp=temp.next;
        }
        if(temp.next==head){
            return head;
        }
        temp.next=temp.next.next;
        return head;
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
        e.next=a;

        display(a);
        System.out.println();

        a=reverse(a);
        System.out.println();
        display(a);

        a=deleteAthead(a);
        System.out.println();
        display(a);

        a=deleteAttail(a);
        System.out.println();
        display(a);

        a=deleteAtpos(a,2);
        System.out.println();
        display(a);
    }
}


