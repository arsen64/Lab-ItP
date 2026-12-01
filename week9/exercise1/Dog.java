public class Dog extends Creature {
    @Override
    public void bear() {
        setName("Rex");
        setAlive(true);
        System.out.println("The " + getClass().getSimpleName() + " " + getName() + " was born");
    }

    @Override
    public void die() {
        setAlive(false);
        System.out.println("The " + getClass().getSimpleName() + " " + getName() + " has died");
    }

    public void bark() {
        System.out.println(getName() + " says: Woof!");
    }
}
