import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Owner anna = new Owner("Anna", "Ivanova", 28);
        Owner boris = new Owner("Boris", "Petrov", 41);

        List<Cat> cats = new ArrayList<>();
        cats.add(new Cat(1, "Murzik", anna, 7));
        cats.add(new Cat(2, "Tom", boris, 4));

        List<Snake> snakes = new ArrayList<>();
        snakes.add(new Snake(3, "Kaa", boris, 9));

        List<Rabbit> rabbits = new ArrayList<>();
        rabbits.add(new Rabbit(4, "Bugs", anna, 12.5));
        rabbits.add(new Rabbit(5, "Murzik", boris, 10.0));

        VeterinaryClinic clinic = new VeterinaryClinic();

        System.out.println("Adding cats, snakes and rabbits:");
        VeterinaryClinic.addPets(clinic.getPets(), cats);
        VeterinaryClinic.addPets(clinic.getPets(), snakes);
        VeterinaryClinic.addPets(clinic.getPets(), rabbits);
        VeterinaryClinic.displayPets(clinic.getPets());

        System.out.println("Adding the cats once more (the ids are already used):");
        VeterinaryClinic.addPets(clinic.getPets(), cats);

        System.out.println("Adding a different animal with a busy id:");
        List<Rabbit> another = new ArrayList<>();
        another.add(new Rabbit(1, "Thumper", anna, 11.0));
        VeterinaryClinic.addPets(clinic.getPets(), another);

        System.out.println("The clinic has " + clinic.getPets().size() + " pets:");
        VeterinaryClinic.displayPets(clinic.getPets());
    }
}
