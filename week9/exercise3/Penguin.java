public class Penguin implements Living, Swimmable {
    private boolean swimming = false;

    @Override
    public void swim() {
        swimming = true;
        System.out.println("Penguin swims");
    }

    @Override
    public void stopSwimming() {
        if (swimming) {
            swimming = false;
            System.out.println("Penguin stops swimming");
        } else {
            System.out.println("Penguin is not swimming, nothing to stop");
        }
    }
}
