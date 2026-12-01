import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

public class Main {
    static void displayAnimals(Collection<? extends Animal> animals) {
        for (Animal animal : animals) {
            System.out.println("  " + animal);
        }
    }

    static void makeTalk(Collection<? extends Animal> animals) {
        for (Animal animal : animals) {
            animal.voice();
        }
    }

    static <T extends Animal> void addAnimals(Collection<? super T> destination, Collection<? extends T> source) {
        for (T animal : source) {
            destination.add(animal);
        }
    }

    public static void main(String[] args) {
        Set<Animal> animals = new HashSet<>();
        Set<Cat> cats = new HashSet<>();
        Set<Dog> dogs = new HashSet<>();

        cats.add(new Cat("Tom", 3));
        cats.add(new Cat("Murzik", 5));
        cats.add(new Cat("Tom", 9));        // not added: the same nickname
        dogs.add(new Dog("Rex", 8));
        dogs.add(new Dog("Sharik", 6));
        animals.add(new Animal("Unknown animal"));

        System.out.println("Cats:");
        displayAnimals(cats);
        System.out.println("Dogs:");
        displayAnimals(dogs);

        addAnimals(animals, cats);
        addAnimals(animals, dogs);
        // addAnimals(cats, dogs);          // error: a dog is not a cat

        System.out.println("All animals (" + animals.size() + "):");
        displayAnimals(animals);

        System.out.println("Everybody talks:");
        makeTalk(animals);
    }
}
