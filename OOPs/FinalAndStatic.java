
class Cricketer{
    //final String country = "India";  //by using "final" keyword now we cant change its value but it cover space for
    static String country; //common country for all objects 
    //final static String country; //by doing this first common variable is create and this is final cant be changed
    int runs;
    String name;
    double avg;
}
public class FinalAndStatic {
    public static void main(String[] args) {
        Cricketer c1 = new Cricketer();
        //c1.country = "Nz";   ERROR

        Cricketer c2 = new Cricketer();
        c1.country = "Australia";
        //c1.country = "nz"; after updating the country c2 obj is also print 'nz'
        System.out.println(c2.country); //this will print also australia due to "static " keyword
    }
}
