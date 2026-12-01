import java.util.ArrayList;
import java.util.List;

public class FinalClassDemonstration {
    public static void main(String[] args) {
        List<Creature> creatures = new ArrayList<>();
        creatures.add(new Human());
        creatures.add(new Dog());
        creatures.add(new Alien());

        for (Creature creature : creatures) {
            creature.bear();
            creature.shoutName();
            creature.die();
        }

        // class Puppy extends Dog { }   // error: Dog is final
    }
}
