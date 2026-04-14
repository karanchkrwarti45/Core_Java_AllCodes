
class Fraction{
    int num;
    int den;
    Fraction(int num , int den){
        this.num  = num;
        this.den = den;
        simplify(num,den);
    }
    void print(){
        System.out.println(num+"/"+den);
    }
    void add(Fraction f){
        num = num * f.den + den * f.num;
        den = den * f.den;
        simplify(num,den);
    }
    void substract(Fraction f){
        num = num * f.den - den * f.num;
        den = den * f.den;
        simplify(num,den);
    }
    void multiply(Fraction f){
        num = num * f.num;
        den = den * f.den;
        simplify(num,den);
    }
    void divide(Fraction f){
        num = num * f.den;
        den = den * f.num;
        simplify(num,den);
    }
    void simplify(int num,int den){
        int gcd = hcf(num,den);
        this.num = num/gcd;
        this.den = den/gcd;
    }
    int hcf(int a,int b){
        if(a==0) return b;
        return hcf(b%a , a);
    }
}
public class FractionClass {
    public static void main(String[] args) {
        Fraction f1 = new Fraction(5,10);
        // f1.print();
        Fraction f2 = new Fraction(10,5);
        //f1.add(f2);
        //f1.print();       // For Addition
        //f2.print();

        f1.multiply(f2);
        f1.print();     // For multiPlication

        // f1.divide(f2);
        // f1.print();   // For Divison
    }
}
