public class InterfaceDemonstration {
    public static void main(String[] args) {
        Duck duck = new Duck();
        duck.live();
        duck.fly();
        duck.stopFlying();
        duck.stopFlying();      // already stopped
        duck.swim();
        duck.stopSwimming();

        System.out.println();

        Living[] living = {new Duck(), new Penguin()};
        for (Living creature : living) {
            creature.live();
            // creature.swim();   // error: Living has no swim()
            if (creature instanceof Swimmable) {
                ((Swimmable) creature).swim();   // after a cast
            }
        }

        System.out.println();

        // Living[] bad = {new Duck(), new Submarine()};   // error: Submarine is not Living
        Swimmable[] swimmers = {new Duck(), new Penguin(), new Submarine()};
        for (Swimmable swimmer : swimmers) {
            swimmer.swim();
        }
    }
}
