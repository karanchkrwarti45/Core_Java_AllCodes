

class Linkedlist{
    Node head;//null
    Node tail;//null
    int size;

    void addAtTail(int val){
        Node temp = new Node(val);
        if(tail == null) head = tail = temp; //mean = linked list is empty
        else{
            tail.next = temp;
            tail = temp;
        }
        size++;
    }

    void addAtHead(int val){
        Node temp = new Node(val);
        if(tail == null) head = tail = temp;  //mean = linked list is empty
        else{
            temp.next = head;
            head = temp;
        }
        size++;
    }

    void deleteAtHead(){
        if(head == null){
            System.out.println("Linked lIst is empty !");
            return;
        }
        head = head.next;
        if(head == null) tail = null;
        size--;
    }

    boolean search(int val){
        if(head == null) return false;
        Node temp = head;
        while(temp != null){
            if(temp.val == val) return true;
            temp = temp.next;
        }
        return false;
    }
    void display(){
        if(head == null) return;
        Node temp = head;
        while(temp != tail.next){
            System.out.print(temp.val+" ");
            temp = temp.next;
        }
        System.out.println();
    }
}
public class LinkedListDataStructure {
    public static void main(String[] args) {
        Linkedlist ll = new Linkedlist();
        ll.addAtTail(10);
        ll.addAtTail(20);
        ll.addAtTail(30);
        ll.addAtTail(40);  ll.display();

        ll.addAtHead(50);  ll.display();

        ll.deleteAtHead();    ll.display();
        System.out.println(ll.size);
        boolean x = ll.search(5);
        System.out.println(x);
    }
}
