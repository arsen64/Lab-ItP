public class Rabbit extends Animal {
    private final double earLength;

    public Rabbit(int id, String nickname, Owner owner, double earLength) {
        super(id, nickname, owner);
        this.earLength = earLength;
    }

    @Override
    protected String details() {
        return "ear length: " + earLength + " cm";
    }
}
