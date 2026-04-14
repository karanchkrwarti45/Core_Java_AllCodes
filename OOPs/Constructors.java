public class Constructors {
    public static class Car{
        String name;
        int price;
        //int length;

        Car(){  //Default constructor

        }

        Car(int x , String s){  //Parameterized Constructor
            price = x;
            name = s;      //This situation of same name construcor is known as constructor overloading
        }
        // Car(String s , int x){   //Parameterized Constructor
        //     price = x;
        //     name = s;
        // }
        Car(String name , int price){   //Parameterized Constructor
            // price = price;//compiler will not identify this thing
            // name = name;
            this.price = price;
            this.name = name;  //by "this" keyword we can solve above problem
        }

        void print(){
            //int price =1623;  //price = 1623 when we initialize in this way inside the function
            System.out.println("Car name = "+name+"\nPrice = "+this.price);//thats why we use here "this" keyword
        }
    }
    public static void main(String[] args) {
        Car c1 = new Car(450000,"Suzuki");//Parameterized Constructor
        c1.print(); 

        Car c2 = new Car("Maruti",45613);//Parameterized Constructor
        c2.print();

        Car c3 = new Car();//Default Constructor
        c3.name = "Bugati";
        c3.price = 4512365;
        c3.print();
    }
}
