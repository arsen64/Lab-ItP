public final class Dog extends Animal {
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
