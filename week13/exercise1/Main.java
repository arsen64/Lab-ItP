import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        // random positive and negative integers
        Random random = new Random();
        List<Integer> numbers = new ArrayList<>();
        for (int i = 0; i < 15; i++) {
            numbers.add(random.nextInt(101) - 50);
        }
        System.out.println("Numbers: " + numbers);

        System.out.print("Absolute values of the numbers divisible by 3:");
        numbers.stream()
                .filter(n -> n % 3 == 0)
                .map(n -> Math.abs(n))
                .forEach(n -> System.out.print(" " + n));
        System.out.println();
    }
}
