package Java_18_Doubly_LL;
class ListNode {
    int val;
    ListNode next;
    ListNode prev;
    ListNode (int val){
        this.val=val;
    }
}
class DLL{
    ListNode head;
    ListNode tail;
    int size;
    void insertAthead(int val){
        ListNode temp = new ListNode(val);
        if(head==null){
            head=tail=temp;
        }
        else {
            temp.next=head;
            head.prev=temp;
            head=temp;
        }
        size++;
    }

    void insertAttail(int val){
        ListNode temp=new ListNode(val);
        if(head==null){
            head=tail=temp;
        }
        else{
            tail.next=temp;
            temp.prev=tail;
            tail=temp;
            temp.next=null;
        }
        size++;
    }

    void display(){
        ListNode temp=head;
        while(temp!=null){
            System.out.print(temp.val+" ");
            temp=temp.next;
        }
        System.out.println();
    }

    void displayReverse(){
        ListNode temp=tail;
        while(temp!=null){
            System.out.print(temp.val+" ");
            temp=temp.prev;
        }
        System.out.println();
    }

    void deleteAthead(){
        if(size==0){
            System.out.println("List is empty");
            return;
        }
        if(size==1){
            head=tail=null;
        }
        else{
            head=head.next;
            head.prev=null;
        }
        size--;
    }

    void deleteAttail(){
        if (size == 0) {
            System.out.println("List id empty");
        }
        if(size==1){
            head=tail=null;
        }
        else{
            tail=tail.prev;
            tail.next=null;
        }
        size--;
    }

    void insert(int idx,int val){
        if(idx<0 || idx>size){
            System.out.println("Invalid index");
            return;
        }
        if(idx==0){
            insertAthead(val);
            return;
        }
        if(idx==size){
            insertAttail(val);
            return;
        }
        ListNode t=new ListNode(val);
        ListNode temp=head;
        for(int i=1;i<=idx-1;i++){
            temp=temp.next;
        }
        t.next=temp.next;
        t.prev=temp;
        temp.next=t;
        t.next.prev=t;
        size++;
    }

    void reverse(){
        ListNode curr=head;
        ListNode frd=null;
        ListNode pre=null;
        tail=head;
        while(curr!=null){
            frd=curr.next;
            curr.next=pre;
            curr.prev=frd;
            pre=curr;
            curr=frd;
        }
        head=pre;
    }
}

public class Java_01_Doubly_LL {
    static void main(String[] args) {
        DLL list=new DLL();
        list.insertAthead(10);
        list.insertAthead(20);
        list.insertAthead(30);
        list.insertAthead(40);
        list.display();
        list.displayReverse();
        list.insertAttail(50);
        list.display();
        list.deleteAthead();
        list.display();
        list.deleteAttail();
        list.display();

        list.insert(2,50);
        list.display();

        list.reverse();
        list.display();
    }
}
