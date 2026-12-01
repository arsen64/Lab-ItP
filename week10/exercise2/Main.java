import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    static Scanner scanner = new Scanner(System.in);
    static List<Patient> patients = new ArrayList<>();
    static List<Doctor> doctors = new ArrayList<>();
    static List<Receptionist> receptionists = new ArrayList<>();

    public static void main(String[] args) {
        patients.add(new Patient(1, "Alice"));
        patients.add(new Patient(2, "Bob"));
        doctors.add(new Doctor(1, "House"));
        doctors.add(new Doctor(2, "Watson"));
        receptionists.add(new Receptionist(1, "Pam"));

        while (true) {
            System.out.println("\n1 - patient, 2 - receptionist, 3 - doctor, 0 - exit");
            int type = readInt();
            if (type == 0) {
                return;
            } else if (type == 1) {
                patientMenu();
            } else if (type == 2) {
                receptionistMenu();
            } else if (type == 3) {
                doctorMenu();
            } else {
                System.out.println("Error: wrong input");
            }
        }
    }

    static void patientMenu() {
        Patient patient = choose(patients, "patient");
        if (patient == null) {
            return;
        }
        System.out.println("1 - show my bill, 2 - pay my bill");
        int action = readInt();
        if (action == 1) {
            System.out.println(patient.getBill() == null ? "You have no bill" : patient.getBill());
        } else if (action == 2) {
            patient.payBill();
        }
    }

    static void receptionistMenu() {
        Receptionist receptionist = choose(receptionists, "receptionist");
        if (receptionist == null) {
            return;
        }
        System.out.println("1 - give appointment, 2 - generate bill");
        int action = readInt();
        if (action == 1) {
            Patient patient = choose(patients, "patient");
            Doctor doctor = choose(doctors, "doctor");
            if (patient != null && doctor != null) {
                receptionist.giveAppointment(patient, doctor);
            }
        } else if (action == 2) {
            Patient patient = choose(patients, "patient");
            if (patient == null) {
                return;
            }
            System.out.print("Bill name (one word) and amount: ");
            String name = scanner.next();
            if (!scanner.hasNextDouble()) {
                scanner.next();
                System.out.println("Error: the amount must be a number");
                return;
            }
            receptionist.generateBill(patient, name, scanner.nextDouble());
        }
    }

    static void doctorMenu() {
        Doctor doctor = choose(doctors, "doctor");
        if (doctor == null) {
            return;
        }
        System.out.println("1 - check patient, 2 - show my patients");
        int action = readInt();
        if (action == 1) {
            Patient patient = choose(patients, "patient");
            if (patient != null) {
                doctor.check(patient);
            }
        } else if (action == 2) {
            System.out.println(doctor.getPatients());
        }
    }

    // asks for the id of the user, returns null if there is no such user
    static <T extends User> T choose(List<T> users, String role) {
        System.out.print("Choose " + role + " " + users + ": ");
        int id = readInt();
        if (id < 1 || id > users.size()) {
            System.out.println("Error: there is no such " + role);
            return null;
        }
        return users.get(id - 1);
    }

    // returns 0 if the input is over and -1 if it is not a number
    static int readInt() {
        if (!scanner.hasNext()) {
            return 0;
        }
        if (!scanner.hasNextInt()) {
            scanner.next();
            return -1;
        }
        return scanner.nextInt();
    }
}
