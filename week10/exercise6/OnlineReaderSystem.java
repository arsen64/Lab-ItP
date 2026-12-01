import java.util.Scanner;

public class OnlineReaderSystem {
    private final Library library = new Library();
    private final UserManager userManager = new UserManager();
    private final Display display = new Display();
    private final Scanner scanner = new Scanner(System.in);

    private Book activeBook = null;
    private int page = 0;

    public OnlineReaderSystem() {
        library.addBook(new Book(1, "Java Basics", "A. Coder",
                new String[] {"Java programs consist of classes.", "A class has fields and methods."}));
        library.addBook(new Book(2, "Collections Guide", "B. Lister",
                new String[] {"A List keeps the order.", "A Set has no duplicates.", "A Map stores pairs."}));
    }

    public void run() {
        while (true) {
            display.showMenu();
            int choice = readInt();
            if (choice == 0) {
                return;
            } else if (choice == 1) {
                System.out.print("Name: ");
                userManager.createUser(scanner.next());
                activeBook = null;      // only one active book
            } else if (choice == 2) {
                extendMembership();
            } else if (choice == 3) {
                System.out.print("Search (one word): ");
                display.showBooks(library.search(scanner.next()));
            } else if (choice == 4) {
                openBook();
            } else if (choice == 5 || choice == 6) {
                turnPage(choice == 5 ? 1 : -1);
            } else {
                System.out.println("Error: wrong input");
            }
        }
    }

    private void extendMembership() {
        if (userManager.getActiveUser() == null) {
            System.out.println("Error: create a user first");
            return;
        }
        System.out.print("Months: ");
        int months = readInt();
        if (months <= 0) {
            System.out.println("Error: wrong number of months");
            return;
        }
        userManager.extendMembership(months);
        System.out.println("Months of membership left: " + userManager.getActiveUser().getMonths());
    }

    private void openBook() {
        User user = userManager.getActiveUser();
        if (user == null) {
            System.out.println("Error: create a user first");
            return;
        }
        if (user.getMonths() == 0) {
            System.out.println("Error: the membership is over, extend it");
            return;
        }
        System.out.print("Book id: ");
        Book book = library.findById(readInt());
        if (book == null) {
            System.out.println("Error: there is no such book");
            return;
        }
        activeBook = book;
        page = 0;
        display.showPage(activeBook, page);
    }

    private void turnPage(int step) {
        if (activeBook == null) {
            System.out.println("Error: no book is open");
        } else if (page + step < 0 || page + step >= activeBook.getPages().length) {
            System.out.println("There is no such page");
        } else {
            page += step;
            display.showPage(activeBook, page);
        }
    }

    // returns 0 if the input is over and -1 if it is not a number
    private int readInt() {
        if (!scanner.hasNext()) {
            return 0;
        }
        if (!scanner.hasNextInt()) {
            scanner.next();
            return -1;
        }
        return scanner.nextInt();
    }
}
