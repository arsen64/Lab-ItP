import java.util.ArrayList;
import java.util.List;

public class AbstractClassDemonstration {
    public static void main(String[] args) {
        Human human = new Human();
        human.shoutName();      // no name yet
        human.bear();
        human.shoutName();
        human.die();

        Dog dog = new Dog();
        dog.bear();
        dog.bark();
        dog.die();

        System.out.println();

        // a list of creatures of different types
        List<Creature> creatures = new ArrayList<>();
        creatures.add(new Human());
        creatures.add(new Dog());
        creatures.add(new Alien());

        for (Creature creature : creatures) {
            creature.bear();
        }
        for (Creature creature : creatures) {
            creature.die();
        }

        System.out.println();

        Creature creature = new Dog();
        creature.bear();
        // creature.bark();   // error: Creature has no bark()
        if (creature instanceof Dog) {
            ((Dog) creature).bark();   // works after a cast
        }
    }
}
