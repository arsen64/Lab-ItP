public class Main {
    public static void main(String[] args) {
        System.out.println("--- Without generics ---");
        SimpleLibrary simple = new SimpleLibrary();
        simple.add(new Book("Java Basics", "A. Coder"));
        simple.add(new Video("Inheritance in 10 minutes", 10));
        simple.add(new Newspaper("Daily News", "2026-12-01"));
        simple.add("not a media");        // the compiler allows it
        simple.display();

        Book book = (Book) simple.get(0);     // a cast is needed
        System.out.println("First book: " + book);
        try {
            Book wrong = (Book) simple.get(1);    // fails at run time
            System.out.println(wrong);
        } catch (ClassCastException e) {
            System.out.println("ClassCastException: item 1 is not a Book");
        }

        System.out.println();
        System.out.println("--- With generics ---");
        Library<Book> books = new Library<>();
        books.add(new Book("Java Basics", "A. Coder"));
        books.add(new Book("Generics Guide", "B. Typed"));
        // books.add(new Video("Some video", 5));    // error
        Book found = books.findByTitle("Generics Guide");   // no cast
        System.out.println("Found: " + found);
        books.display();

        Library<Video> videos = new Library<>();
        videos.add(new Video("Inheritance in 10 minutes", 10));
        videos.display();

        Library<Newspaper> newspapers = new Library<>();
        newspapers.add(new Newspaper("Daily News", "2026-12-01"));
        newspapers.display();

        Library<Media> everything = new Library<>();
        everything.add(new Book("Java Basics", "A. Coder"));
        everything.add(new Video("Inheritance in 10 minutes", 10));
        everything.add(new Newspaper("Daily News", "2026-12-01"));
        System.out.println("Everything (" + everything.size() + "):");
        everything.display();
    }
}
