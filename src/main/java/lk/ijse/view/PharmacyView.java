package lk.ijse.view;

import lk.ijse.dto.Medicine;
import lk.ijse.dto.Patient;
import lk.ijse.dto.Prescription;
import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

public class PharmacyView {
    private Scanner scanner = new Scanner(System.in);

    public void displayMenu() {
        System.out.println("\n========== PHARMACY MANAGEMENT SYSTEM ==========");
        System.out.println("1. Manage Patients");
        System.out.println("2. Manage Medicines");
        System.out.println("3. Process Prescription");
        System.out.println("4. Cancel Prescription");
        System.out.println("5. View Inventory Report");
        System.out.println("6. View All Prescriptions");
        System.out.println("0. Exit");
        System.out.print("Enter choice: ");
    }

    public void displayPatientMenu() {
        System.out.println("\n----- Patient Management -----");
        System.out.println("1. Add Patient");
        System.out.println("2. View Patient");
        System.out.println("3. View All Patients");
        System.out.println("4. Update Patient");
        System.out.println("5. Delete Patient");
        System.out.println("0. Back");
        System.out.print("Enter choice: ");
    }

    public void displayMedicineMenu() {
        System.out.println("\n----- Medicine Management -----");
        System.out.println("1. Add Medicine");
        System.out.println("2. View Medicine");
        System.out.println("3. View All Medicines");
        System.out.println("4. Update Medicine");
        System.out.println("5. Delete Medicine");
        System.out.println("0. Back");
        System.out.print("Enter choice: ");
    }

    public int getChoice() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public Patient getPatientInput() {
        System.out.print("Enter patient name: ");
        String name = scanner.nextLine();
        System.out.print("Enter contact: ");
        String contact = scanner.nextLine();
        return new Patient(name, contact);
    }

    public Patient getPatientUpdateInput() {
        System.out.print("Enter patient ID: ");
        int id = Integer.parseInt(scanner.nextLine());
        System.out.print("Enter new name: ");
        String name = scanner.nextLine();
        System.out.print("Enter new contact: ");
        String contact = scanner.nextLine();
        return new Patient(id, name, contact);
    }

    public int getPatientId() {
        System.out.print("Enter patient ID: ");
        return Integer.parseInt(scanner.nextLine());
    }

    public Medicine getMedicineInput() {
        System.out.print("Enter medicine name: ");
        String name = scanner.nextLine();
        System.out.print("Enter unit price: ");
        BigDecimal price = new BigDecimal(scanner.nextLine());
        System.out.print("Enter stock quantity: ");
        int stock = Integer.parseInt(scanner.nextLine());
        return new Medicine(name, price, stock);
    }

    public Medicine getMedicineUpdateInput() {
        System.out.print("Enter medicine ID: ");
        int id = Integer.parseInt(scanner.nextLine());
        System.out.print("Enter new name: ");
        String name = scanner.nextLine();
        System.out.print("Enter new unit price: ");
        BigDecimal price = new BigDecimal(scanner.nextLine());
        System.out.print("Enter new stock quantity: ");
        int stock = Integer.parseInt(scanner.nextLine());
        return new Medicine(id, name, price, stock);
    }

    public int getMedicineId() {
        System.out.print("Enter medicine ID: ");
        return Integer.parseInt(scanner.nextLine());
    }

    public Prescription getPrescriptionInput() {
        System.out.print("Enter patient ID: ");
        int patientId = Integer.parseInt(scanner.nextLine());
        System.out.print("Enter medicine ID: ");
        int medicineId = Integer.parseInt(scanner.nextLine());
        return new Prescription(patientId, medicineId);
    }

    public int getPrescriptionId() {
        System.out.print("Enter prescription ID: ");
        return Integer.parseInt(scanner.nextLine());
    }

    public void displayPatient(Patient patient) {
        if (patient != null) {
            System.out.println("\n" + patient);
        } else {
            System.out.println("Patient not found!");
        }
    }

    public void displayPatients(List<Patient> patients) {
        System.out.println("\n===== All Patients =====");
        if (patients.isEmpty()) {
            System.out.println("No patients found.");
        } else {
            for (Patient p : patients) {
                System.out.println(p);
            }
        }
    }

    public void displayMedicine(Medicine medicine) {
        if (medicine != null) {
            System.out.println("\n" + medicine);
        } else {
            System.out.println("Medicine not found!");
        }
    }

    public void displayMedicines(List<Medicine> medicines) {
        System.out.println("\n===== Inventory Report =====");
        if (medicines.isEmpty()) {
            System.out.println("No medicines found.");
        } else {
            for (Medicine m : medicines) {
                System.out.println(m);
            }
        }
    }

    public void displayPrescriptions(List<Prescription> prescriptions) {
        System.out.println("\n===== All Prescriptions =====");
        if (prescriptions.isEmpty()) {
            System.out.println("No prescriptions found.");
        } else {
            for (Prescription p : prescriptions) {
                System.out.println(p);
            }
        }
    }

    public void displayMessage(String message) {
        System.out.println("\n" + message);
    }

    public void displayError(String error) {
        System.err.println("\nERROR: " + error);
    }
}