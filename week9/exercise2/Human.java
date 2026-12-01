public final class Human extends Animal {
    @Override
    public void bear() {
        setName("Adam");
        setAlive(true);
        System.out.println("The " + getClass().getSimpleName() + " " + getName() + " was born");
    }

    @Override
    public void die() {
        setAlive(false);
        System.out.println("The " + getClass().getSimpleName() + " " + getName() + " has died");
    }
}
