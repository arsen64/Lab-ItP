public abstract class Media {
    private final String title;

    protected Media(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + " '" + title + "'";
    }
}
