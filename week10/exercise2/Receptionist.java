public class Receptionist extends User {
    public Receptionist(int id, String name) {
        super(id, name);
    }

    public void giveAppointment(Patient patient, Doctor doctor) {
        if (patient.getReceptionist() != null) {
            System.out.println(patient.getName() + " already has an appointment");
            return;
        }
        patient.setAppointment(this, doctor);
        System.out.println(patient.getName() + " has an appointment to " + doctor.getName());
    }

    public void generateBill(Patient patient, String name, double amount) {
        if (amount <= 0) {
            System.out.println("Error: the amount must be positive");
        } else if (patient.getBill() != null && !patient.getBill().isPaid()) {
            System.out.println("Error: the previous bill is not paid");
        } else {
            patient.setBill(new Bill(name, amount, this));
            System.out.println("Bill is generated for " + patient.getName());
        }
    }
}
