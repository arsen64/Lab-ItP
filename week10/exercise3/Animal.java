public class Animal {
    private final String name;
    private final String species;

    public Animal(String name, String species) {
        this.name = name;
        this.species = species;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return name + " (" + species + ")";
    }
}
