import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Aviary<Wolf, Integer> wolfs = new Aviary<Wolf, Integer>();
        wolfs.animals[0] = new Wolf();
        wolfs.number = 12;
        wolfs.addAnimal(new Wolf());
        // В качестве дженериков нельзя использовать
        // примитивные типы
        Aviary<Tiger, Integer> tigers = new Aviary<Tiger, Integer>();
        tigers.animals[0] = new Tiger();
        tigers.number = 16;

        tigers.giveFood(new StringBuilder());
        tigers.giveFood("grass");

        Aviary<Predator, Integer> test = new Aviary<>();
        //wildcard (?)
        ArrayList<? super Predator> a = new ArrayList<>();// ?super - все классы до Predator
        ArrayList<? extends Predator> list1 = new ArrayList<>();
        list1.add(new Wolf());

        ArrayList<Tiger> b2 = new ArrayList<>();
        printAnimals(b2);

        ArrayList<Animal> b3 = new ArrayList<>();
        printAnimals(b3);// ?extends - все классы после Predator


    }
    public static void printAnimals(ArrayList<? extends Predator> a){

    }
}