public class Cat extends Animal {
    private final int purLoudness;

    public Cat(int id, String nickname, Owner owner, int purLoudness) {
        super(id, nickname, owner);
        this.purLoudness = purLoudness;
    }

    @Override
    protected String details() {
        return "purr loudness: " + purLoudness;
    }
}
