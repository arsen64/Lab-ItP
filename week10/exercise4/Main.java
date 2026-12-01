import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        Set<String> words = new LinkedHashSet<>();
        words.add("java");
        words.add("set");
        words.add("collection");
        words.add("map");
        words.add("list");
        words.add("iterator");
        words.add("java");

        System.out.println("Before: " + words);

        // remove the words with odd length
        Iterator<String> iterator = words.iterator();
        while (iterator.hasNext()) {
            String word = iterator.next();
            if (word.length() % 2 != 0) {
                iterator.remove();
            }
        }

        System.out.println("After:  " + words);
    }
}
