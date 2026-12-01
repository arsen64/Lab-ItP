import java.util.ArrayList;
import java.util.List;

public class Library {
    private final List<Book> books = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
    }

    public Book findById(int id) {
        for (Book book : books) {
            if (book.getId() == id) {
                return book;
            }
        }
        return null;
    }

    // books with the text in the title or in the author
    public List<Book> search(String text) {
        List<Book> found = new ArrayList<>();
        for (Book book : books) {
            String info = (book.getTitle() + " " + book.getAuthor()).toLowerCase();
            if (info.contains(text.toLowerCase())) {
                found.add(book);
            }
        }
        return found;
    }
}
