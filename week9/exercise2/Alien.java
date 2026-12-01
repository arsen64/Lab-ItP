public class Alien extends Creature {
    @Override
    public void bear() {
        setName("Zorg");
        setAlive(true);
        System.out.println("The " + getClass().getSimpleName() + " " + getName() + " was born");
    }

    @Override
    public void die() {
        setAlive(false);
        System.out.println("The " + getClass().getSimpleName() + " " + getName() + " has died");
    }
}
