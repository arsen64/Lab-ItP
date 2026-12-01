public class Patient extends User {
    private Receptionist receptionist;   // gave the appointment
    private Doctor doctor;
    private boolean checked = false;
    private Bill bill;

    public Patient(int id, String name) {
        super(id, name);
    }

    public Receptionist getReceptionist() {
        return receptionist;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public boolean isChecked() {
        return checked;
    }

    public Bill getBill() {
        return bill;
    }

    public void setAppointment(Receptionist receptionist, Doctor doctor) {
        this.receptionist = receptionist;
        this.doctor = doctor;
    }

    public void setChecked() {
        checked = true;
    }

    public void setBill(Bill bill) {
        this.bill = bill;
    }

    public void payBill() {
        if (bill == null) {
            System.out.println("You have no bill");
        } else if (bill.isPaid()) {
            System.out.println("The bill is already paid");
        } else {
            bill.pay();
            System.out.println("The bill is paid");
        }
    }
}
