public class Main {
    public static void main(String[] args) {
        Stack<String> words = new Stack<>();
        words.push("first");
        words.push("second");
        words.push("third");
        while (!words.isEmpty()) {
            System.out.println(words.pop());
        }

        Stack<Integer> numbers = new Stack<>();
        numbers.push(1);
        int sum = numbers.pop() + 10;
        System.out.println("sum = " + sum);

        try {
            numbers.pop();
        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
