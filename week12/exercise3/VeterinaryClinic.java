import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class VeterinaryClinic {
    private final Map<Integer, Animal> pets = new HashMap<>();

    public Map<Integer, Animal> getPets() {
        return pets;
    }

    public static void displayPets(Map<Integer, ? extends Animal> pets) {
        if (pets.isEmpty()) {
            System.out.println("  no pets");
        }
        for (Map.Entry<Integer, ? extends Animal> entry : pets.entrySet()) {
            System.out.println("  " + entry.getValue());
        }
    }

    public static <T extends Animal> void addPets(Map<Integer, ? super T> target, Collection<? extends T> source) {
        for (T pet : source) {
            if (target.containsKey(pet.getId())) {
                System.out.println("  Error: id " + pet.getId() + " is already used, '" + pet.getNickname()
                        + "' is not added");
            } else {
                target.put(pet.getId(), pet);
            }
        }
    }
}
