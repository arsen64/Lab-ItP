import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter some words separated by spaces:");
        if (!scanner.hasNextLine()) {
            System.out.println("Error: there is no input");
            return;
        }
        String line = scanner.nextLine().trim().toLowerCase();
        if (line.isEmpty()) {
            System.out.println("Error: the input is empty");
            return;
        }

        Map<String, Integer> counts = new LinkedHashMap<>();
        for (String word : line.split("\\s+")) {
            if (counts.containsKey(word)) {
                counts.put(word, counts.get(word) + 1);
            } else {
                counts.put(word, 1);
            }
        }

        boolean hasRepeats = false;
        for (Map.Entry<String, Integer> entry : counts.entrySet()) {
            if (entry.getValue() > 1) {
                System.out.println("'" + entry.getKey() + "' is repeated " + entry.getValue() + " times");
                hasRepeats = true;
            }
        }
        if (!hasRepeats) {
            System.out.println("There are no repeated words");
        }
    }
}
