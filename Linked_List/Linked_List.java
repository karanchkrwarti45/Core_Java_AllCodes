class Node{
    int val;
    Node next;

    Node(int val){
        this.val = val;
    }
}

class Linkedlist{
    Node head;
    Node tail;
    int size=0;

    void delete(int idx){
        if(idx < 0 || idx >= size){
            System.out.println("Invalid Index !");
            return;
        }
        if(idx == 0 ){
            deleteAtHead();
            return;
        }
        Node temp = head;
        for(int i=1;i<=idx-1;i++){
            temp = temp.next;
        }
        temp.next = temp.next.next;

        if(idx == size - 1) tail = temp;
        size--;
    }
    void insert(int val,int idx){
        Node temp = head;
        if(idx < 0 || idx > size) {
            System.out.print("Invalid Index !");
        }
        else if(idx == 0) addAtHead(val);
        else if(idx == size) addAtTail(val);
        else{
            for(int i=0;i<idx-1;i++){
                temp = temp.next;
            }
            Node t = new Node(val);
            t.next = temp.next;
            temp.next = t;
            size++;
        }
    }
    void addAtTail(int val){ //T.C = O(1)
                             // A.S = O(1)
        Node temp = new Node(val);
        if(tail == null) head = tail = temp;
        else{
            tail.next = temp;
            tail = temp;
        }
        size++;
    }
    void addAtHead(int val){ //T.C = O(1)
                             // A.S = O(1)
        Node temp = new Node(val);
        if(head == null) head = tail = temp;
        else{
            temp.next = head;
            head = temp;
        }
        size++;
    }
    void deleteAtHead(){ //T.C = O(1)
                        // A.S = O(1)
        if(head == null){
            System.out.println("linked List is already empty !");
            return;
        }
        head = head.next;
        if(head == null) tail = null;
        size--;
    }
    void deleteAtTail(){
        if(head == null){
            System.out.println("Linked List is already empty !");
            return;
        }
        Node temp = head;
        if(head.next == null){
            tail = null;
        }
        else{
            for(int i=0;i<size-2;i++){
                temp = temp.next;
            }
            temp.next = temp.next.next;  //temp.next.next = null
            tail = temp;
        }
        size--;
    }
    void display(){  // T.C = O(n)
        if(head == null) return;
        Node temp = head;
        while(temp != null){
            System.out.print(temp.val+" ");
            temp = temp.next;
        }
        System.out.println();
    }
}

public class Linked_List {
    public static void main(String[] args) {
        Linkedlist ll = new Linkedlist();
        ll.addAtTail(10);
        ll.addAtTail(20);
        ll.addAtTail(30);
        ll.addAtTail(40);
        ll.display();

        // ll.insert(15,1);
        // ll.display();

        // ll.deleteAtTail();
        // ll.display();

        ll.delete(3);
        ll.display();
        System.out.println(ll.size);
    }
}
