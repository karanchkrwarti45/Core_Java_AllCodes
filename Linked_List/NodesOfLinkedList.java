
class Nodes{
    int data;
    Nodes next; //null

    Nodes(int data){
        this.data = data;
    }
}
public class NodesOfLinkedList {  //a.next.next = address of c
    public static void main(String[] args) {
        Nodes a = new Nodes(10);
       // a.data = 10;

        Nodes b = new Nodes(20);
        //b.data = 20;

        Nodes c = new Nodes(30);
        //c.data = 30;

        Nodes d = new Nodes(40);
        //d.data = 40;

        a.next = b;
        b.next = c;
        c.next = d;
    }
}
