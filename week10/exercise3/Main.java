import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Animal> animals = new ArrayList<>();

        add(animals, new Animal("Murzik", "cat"));
        add(animals, new Animal("Sharik", "dog"));
        add(animals, new Animal("Burenka", "cow"));
        display(animals);

        update(animals, 1, new Animal("Rex", "dog"));
        display(animals);

        remove(animals, 0);
        remove(animals, 10);
        display(animals);
    }

    static void add(List<Animal> animals, Animal animal) {
        animals.add(animal);
        System.out.println("Added: " + animal);
    }

    static void remove(List<Animal> animals, int index) {
        if (index < 0 || index >= animals.size()) {
            System.out.println("Error: there is no animal with index " + index);
            return;
        }
        Animal removed = animals.remove(index);
        System.out.println("Removed: " + removed);
    }

    static void update(List<Animal> animals, int index, Animal animal) {
        if (index < 0 || index >= animals.size()) {
            System.out.println("Error: there is no animal with index " + index);
            return;
        }
        Animal old = animals.set(index, animal);
        System.out.println("Updated: " + old + " -> " + animal);
    }

    static void display(List<Animal> animals) {
        System.out.println("Animals (" + animals.size() + "):");
        for (int i = 0; i < animals.size(); i++) {
            System.out.println("  " + i + ": " + animals.get(i));
        }
    }
}
