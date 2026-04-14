

public class DisplayList {
    // public static void printRecursively(Node head){
    //     //Node temp = head;
    //     if(head == null){
    //         // System.out.println(temp.val+" ");
    //         return;
    //     }
    //     System.out.print(head.val+" ");
    //     printRecursively(head.next);
    // }

    // public static void display(Node head){
    //     Node temp = head;
    //     while(temp != null){
    //         System.out.print(temp.val+" ");
    //         temp = temp.next;
    //     }
    //     System.out.println();
    // }
    public static void main(String[] args) {
        Node a = new Node(10);
       // a.data = 10;

        Node b = new Node(20);
        //b.data = 20;

        Node c = new Node(30);
        //c.data = 30;

        Node d = new Node(40);

        a.next = b;
        b.next = c;
        c.next = d;

        //display(a);
        //printRecursively(a);
        System.out.println(get(a,1));
    }

    private static int get(Node head, int idx) {
        Node temp = head;
        for(int i=1;i<=idx;i++){
            temp = temp.next;
        }
        return temp.val;
    }
}
