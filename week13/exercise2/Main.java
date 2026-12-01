import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Main {
    private static final String SYMBOLS = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";

    public static void main(String[] args) {
        Random random = new Random();

        // random strings of different lengths with letters and digits
        List<String> strings = new ArrayList<>();
        for (int i = 0; i < 20; i++) {
            int length = random.nextInt(6);
            StringBuilder text = new StringBuilder();
            for (int j = 0; j < length; j++) {
                text.append(SYMBOLS.charAt(random.nextInt(SYMBOLS.length())));
            }
            strings.add(text.toString());
        }

        // duplicate all the values
        strings.addAll(new ArrayList<>(strings));
        System.out.println("List (" + strings.size() + " strings): " + strings);

        // distinct non-empty strings with only letters, sorted
        System.out.println("Only letters, distinct and sorted:");
        strings.stream()
                .filter(s -> !s.isEmpty())
                .filter(s -> s.matches("[a-zA-Z]+"))
                .distinct()
                .sorted()
                .forEach(s -> System.out.println("  " + s));
    }
}
