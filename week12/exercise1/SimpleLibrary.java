import java.util.Arrays;

public class SimpleLibrary {
    private Object[] items = new Object[2];
    private int size = 0;

    public void add(Object item) {
        if (size == items.length) {
            items = Arrays.copyOf(items, size * 2);
        }
        items[size++] = item;
    }

    public Object get(int index) {
        return items[index];
    }

    public int size() {
        return size;
    }

    public Object findByTitle(String title) {
        for (int i = 0; i < size; i++) {
            if (items[i] instanceof Media && ((Media) items[i]).getTitle().equals(title)) {
                return items[i];
            }
        }
        return null;
    }

    public void display() {
        for (int i = 0; i < size; i++) {
            System.out.println("  " + items[i]);
        }
    }
}
