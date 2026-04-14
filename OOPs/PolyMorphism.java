public class PolyMorphism {
    
    public static class Dog{
        void speak(){
            System.out.println("Bhau Bhau");
        }
    }
    public static class Pikachu{
        void speak(){
            System.out.println("Pika Pika");
        }
    }
    public static class Cat{
        void speak(){
            System.out.println("meow meow");
        }
    }
    public static class Human{
        void speak(){
            System.out.println("Hello");
        }
    }
    public static void main(String[] args) {
        Dog d = new Dog();
        Pikachu p = new Pikachu();
        Cat c = new Cat();
        Human h = new Human();

        d.speak();
        p.speak();
        c.speak();
        h.speak();
    }
}
