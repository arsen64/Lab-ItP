public class Main {
    public static void main(String[] args) {
        Dictionary<String, Integer> ages = new Dictionary<>();
        System.out.println("Empty: " + ages.isEmpty());

        ages.put("Anna", 28);
        ages.put("Boris", 41);
        ages.put("Anna", 29);      // replaces the old value

        System.out.println("Anna: " + ages.get("Anna"));
        System.out.println("Unknown: " + ages.get("Nobody"));
        System.out.println("Keys: " + ages.keys());
        System.out.println("Values: " + ages.values());
        System.out.println("Empty: " + ages.isEmpty());
    }
}
