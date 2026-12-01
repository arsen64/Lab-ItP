public class Cat extends Animal {
    private final int purLoudness;

    public Cat(String nickname, int purLoudness) {
        super(nickname);
        this.purLoudness = purLoudness;
    }

    public int getPurLoudness() {
        return purLoudness;
    }

    @Override
    public void voice() {
        System.out.println(getNickname() + " purrs: purr (loudness " + purLoudness + ")");
    }
}
