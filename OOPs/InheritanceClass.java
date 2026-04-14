//Single Inheritance
class Pokemon{  //parent class
    String type;
    int power;
    
    Pokemon(String type , int power){
        this.type = type;
        this.power = power;
    }
    void print(){
        System.out.println(type+" "+power);
    }
    Pokemon(){

    }
}
class LegendaryPokemon extends Pokemon{ // sub/child/derived class
    String ability;
}

public class InheritanceClass {
    public static void main(String[] args) {
        LegendaryPokemon p1 = new LegendaryPokemon();
        p1.ability = "Osam";
        System.out.println(p1.ability);
        p1.power = 45;
        p1.type = "Fire";
        p1.print();

        Pokemon p2 = new Pokemon("fire",456);
        p2.print();
    }
}
