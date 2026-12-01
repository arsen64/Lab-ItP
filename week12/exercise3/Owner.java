public class Owner {
    private final String name;
    private final String surname;
    private final int age;

    public Owner(String name, String surname, int age) {
        this.name = name;
        this.surname = surname;
        this.age = age;
    }

    @Override
    public String toString() {
        return name + " " + surname + ", " + age;
    }
}
