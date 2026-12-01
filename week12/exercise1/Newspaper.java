public class Newspaper extends Media {
    private final String date;

    public Newspaper(String title, String date) {
        super(title);
        this.date = date;
    }

    public String getDate() {
        return date;
    }

    @Override
    public String toString() {
        return super.toString() + " from " + date;
    }
}
