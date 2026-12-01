public class Video extends Media {
    private final int minutes;

    public Video(String title, int minutes) {
        super(title);
        this.minutes = minutes;
    }

    public int getMinutes() {
        return minutes;
    }

    @Override
    public String toString() {
        return super.toString() + " (" + minutes + " min)";
    }
}
