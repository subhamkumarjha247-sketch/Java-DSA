package Java_16_Linked_List;
class Node{         //  USER DEFINE DATA TYPE
    int val;
    Node next;
    Node(int val){
        this.val=val;
    }
}
class Linkedlist{       //  USER DEFINE DATA STRUCTURE
    Node head;
    Node tail;
    int size;
    int  search(int val){
        if(head==null){
            return -1;
        }
        Node temp = head;
        int idx = 0;
        while(temp != null){
            if(temp.val == val){
                return idx;
            }
            temp=temp.next;
            idx++;
        }
        return -1;
    }
    void addAtHead(int val){
        Node temp = new Node(val);
            if(head == null){
                head=tail=temp;
            }
            else {
                temp.next=head;
                head=temp;
            }
            size++;
    }

    void addAtTail(int val){
        Node temp = new Node(val);
        if (tail == null) {
            head = tail = temp;
        }
        else{
            tail.next=temp;
            tail=temp;
        }
        size++;
    }

    void display(){
        Node temp=head;
        if(head==null){
            return;
        }
        while(temp!=null){
            System.out.print(temp.val+" ");
            temp=temp.next;
        }
    }

    void deleteAtHead(){
        if (head == null){
            System.out.println("List is empty");
        }
        head = head.next;
        if(head == null){
            tail=null;
        }
        size--;
    }

    void insert(int val, int idx){
        if(idx<0 || idx>size){
            System.out.println("Invalid Index");
            return;
        }
        if(idx==0){
            addAtHead(val);
        }
        else if(idx==size){
            addAtTail(val);
        }
        else{
            Node temp=head;
            for (int i=1;i<idx-1;i++){
                temp=temp.next;
            }
            Node t =new Node(val);
            t.next=temp.next;
            temp.next=t;
            size++;
        }

    }

    int get(int idx){
        Node temp = head;
        for (int i=1;i<=idx;i++){
            temp=temp.next;
        }
        return temp.val;
    }

    void delete(int idx){
        Node temp=head;
        for (int i=1;i<idx-1;i++){
            temp = temp.next;
        }
        temp.next=temp.next.next;
        if(idx == size-1){
            tail=temp;
        }
        size--;
    }

}

public class LinkedList_06_LinkedListDataStructure {

    static void main(String[] args) {
        Linkedlist ll =new Linkedlist();
        ll.addAtTail(10);
        ll.addAtTail(20);
        ll.addAtTail(30);
        ll.addAtTail(40);
        ll.display();
        ll.addAtHead(50);
        System.out.println();
        ll.display();

        ll.addAtTail(60);
        System.out.println();
        ll.display();

        ll.deleteAtHead();
        System.out.println();
        ll.display();

        System.out.println();
        System.out.println(ll.size);

        ll.insert(50,2);
        ll.display();

        System.out.println();
        System.out.println(ll.get(3));

        ll.delete(5);
        ll.display();

    }
}
