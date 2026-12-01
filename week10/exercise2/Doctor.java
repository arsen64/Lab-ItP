import java.util.ArrayList;
import java.util.List;

public class Doctor extends User {
    private final List<Patient> patients = new ArrayList<>();

    public Doctor(int id, String name) {
        super(id, name);
    }

    public List<Patient> getPatients() {
        return patients;
    }

    public void check(Patient patient) {
        if (patient.getDoctor() != this) {
            System.out.println(patient.getName() + " has no appointment to you");
        } else if (patient.isChecked()) {
            System.out.println(patient.getName() + " is already checked");
        } else {
            patient.setChecked();
            patients.add(patient);
            System.out.println(patient.getName() + " is checked");
        }
    }
}
