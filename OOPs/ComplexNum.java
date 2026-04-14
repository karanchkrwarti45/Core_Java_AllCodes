class ComplexNumber{
    double x;
    double y;

    ComplexNumber(double x,double y){
        this.x =x;
        this.y =y;
    }
    void add(ComplexNumber a){  //a receive n2 properties
        x = x + a.x;
        y = y + a.y;
    }
    void multiply(ComplexNumber a){  //a receive n1 properties
        x = ((x*a.x) - (y*a.y));
        y =   ((x*a.y) +(y*a.x));
    }
    void divide(ComplexNumber a){  //a receive n1 properties

        x = ((x * a.x) + (a.y) * y) / (((a.x)*(a.x)) + ((a.y)*(a.y)));
        y = (((a.x) * y) - (x * a.y)) / (((a.x)*(a.x)) + ((a.y)*(a.y)));

    }
    void print(){
        if(y>=0){
            System.out.println(x+" + "+y+"i");
        }
        else{
            System.out.println(x+" - "+(-y)+"i");
        }
    }
}

public class ComplexNum {
    public static void main(String[] args) {
        ComplexNumber n1 = new ComplexNumber(2 , -5);
        n1.print();
        ComplexNumber n2 = new ComplexNumber(3 , 4);
        n2.print();

        n1.add(n2); //n1 call add function and pass n2 obj
        n1.print();//n1 change not n2
        //n2.print();

        n2.multiply(n1); //n2 call multiply function and pass n1 obj properties
        n2.print();
        //n1.print();

        n2.divide(n1);  //  -> n2 / n1
        n2.print();
    }
}
