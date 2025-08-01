import java.io.Serializable;

public class Aviary<T extends Predator, N extends Number & Comparable<Integer>>{// extends - чтобы в дженерик можно было подставить только объекты Predator
    // после & нельзя имплементировать один и тот же интерфейс
    public T[] animals;

    public N number;

    Aviary(){
        //this.animals = new T[10];
    }

    public void addAnimal(T a){}

    public <F extends CharSequence> void giveFood(F arg){}

}
