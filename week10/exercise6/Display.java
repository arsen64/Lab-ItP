import java.util.List;

public class Display {
    public void showMenu() {
        System.out.println("\n1 - new user, 2 - extend membership, 3 - search books");
        System.out.println("4 - open book, 5 - next page, 6 - previous page, 0 - exit");
    }

    public void showBooks(List<Book> books) {
        if (books.isEmpty()) {
            System.out.println("No books found");
        }
        for (Book book : books) {
            System.out.println(book);
        }
    }

    public void showPage(Book book, int page) {
        System.out.println("--- " + book.getTitle() + ", page " + (page + 1) + " of " + book.getPages().length + " ---");
        System.out.println(book.getPages()[page]);
    }
}
