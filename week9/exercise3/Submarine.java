public class Submarine implements Swimmable {
    private boolean swimming = false;

    @Override
    public void swim() {
        swimming = true;
        System.out.println("Submarine swims");
    }

    @Override
    public void stopSwimming() {
        if (swimming) {
            swimming = false;
            System.out.println("Submarine stops swimming");
        } else {
            System.out.println("Submarine is not swimming, nothing to stop");
        }
    }
}
