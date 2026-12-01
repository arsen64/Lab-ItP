public class Duck implements Living, Flyable, Swimmable {
    private boolean swimming = false;
    private boolean flying = false;

    @Override
    public void swim() {
        swimming = true;
        System.out.println("Duck swims");
    }

    @Override
    public void stopSwimming() {
        if (swimming) {
            swimming = false;
            System.out.println("Duck stops swimming");
        } else {
            System.out.println("Duck is not swimming, nothing to stop");
        }
    }

    @Override
    public void fly() {
        flying = true;
        System.out.println("Duck flies");
    }

    @Override
    public void stopFlying() {
        if (flying) {
            flying = false;
            System.out.println("Duck stops flying");
        } else {
            System.out.println("Duck is not flying, nothing to stop");
        }
    }
}
