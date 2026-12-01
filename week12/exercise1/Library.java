import java.util.ArrayList;
import java.util.List;

public class Library<T extends Media> {
    private final List<T> items = new ArrayList<>();

    public void add(T item) {
        items.add(item);
    }

    public T get(int index) {
        return items.get(index);
    }

    public int size() {
        return items.size();
    }

    public T findByTitle(String title) {
        for (T item : items) {
            if (item.getTitle().equals(title)) {
                return item;
            }
        }
        return null;
    }

    public void display() {
        for (T item : items) {
            System.out.println("  " + item);
        }
    }
}
