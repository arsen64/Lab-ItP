public class Dog extends Animal {
    private final int barkingLoudness;

    public Dog(String nickname, int barkingLoudness) {
        super(nickname);
        this.barkingLoudness = barkingLoudness;
    }

    public int getBarkingLoudness() {
        return barkingLoudness;
    }

    @Override
    public void voice() {
        System.out.println(getNickname() + " barks: woof (loudness " + barkingLoudness + ")");
    }
}
