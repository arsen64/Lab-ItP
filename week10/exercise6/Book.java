public class Book {
    private final int id;
    private final String title;
    private final String author;
    private final String[] pages;

    public Book(int id, String title, String author, String[] pages) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.pages = pages;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String[] getPages() {
        return pages;
    }

    @Override
    public String toString() {
        return "#" + id + " " + title + " by " + author + " (" + pages.length + " pages)";
    }
}
