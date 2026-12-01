public class User {
    private final String name;
    private int months;     // months of membership left

    public User(String name, int months) {
        this.name = name;
        this.months = months;
    }

    public String getName() {
        return name;
    }

    public int getMonths() {
        return months;
    }

    public void addMonths(int months) {
        this.months += months;
    }
}
