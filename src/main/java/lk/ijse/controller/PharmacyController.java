package lk.ijse.controller;

import lk.ijse.dto.Medicine;
import lk.ijse.dto.Patient;
import lk.ijse.dto.Prescription;
import lk.ijse.model.MedicineModel;
import lk.ijse.model.PatientModel;
import lk.ijse.model.PrescriptionModel;
import lk.ijse.view.PharmacyView;
import java.sql.SQLException;

public class PharmacyController {
    private PatientModel patientModel = new PatientModel();
    private MedicineModel medicineModel = new MedicineModel();
    private PrescriptionModel prescriptionModel = new PrescriptionModel();
    private PharmacyView view = new PharmacyView();

    public void start() {
        boolean running = true;
        while (running) {
            view.displayMenu();
            int choice = view.getChoice();

            switch (choice) {
                case 1:
                    managePatients();
                    break;
                case 2:
                    manageMedicines();
                    break;
                case 3:
                    processPrescription();
                    break;
                case 4:
                    cancelPrescription();
                    break;
                case 5:
                    viewInventoryReport();
                    break;
                case 6:
                    viewAllPrescriptions();
                    break;
                case 0:
                    running = false;
                    view.displayMessage("Thank you for using Pharmacy Management System!");
                    break;
                default:
                    view.displayError("Invalid choice!");
            }
        }
    }

    private void managePatients() {
        boolean back = false;
        while (!back) {
            view.displayPatientMenu();
            int choice = view.getChoice();

            try {
                switch (choice) {
                    case 1:
                        Patient newPatient = view.getPatientInput();
                        if (patientModel.addPatient(newPatient)) {
                            view.displayMessage("Patient added successfully!");
                        }
                        break;
                    case 2:
                        int id = view.getPatientId();
                        Patient patient = patientModel.getPatient(id);
                        view.displayPatient(patient);
                        break;
                    case 3:
                        view.displayPatients(patientModel.getAllPatients());
                        break;
                    case 4:
                        Patient updatePatient = view.getPatientUpdateInput();
                        if (patientModel.updatePatient(updatePatient)) {
                            view.displayMessage("Patient updated successfully!");
                        }
                        break;
                    case 5:
                        int deleteId = view.getPatientId();
                        if (patientModel.deletePatient(deleteId)) {
                            view.displayMessage("Patient deleted successfully!");
                        }
                        break;
                    case 0:
                        back = true;
                        break;
                    default:
                        view.displayError("Invalid choice!");
                }
            } catch (SQLException e) {
                view.displayError(e.getMessage());
            } catch (Exception e) {
                view.displayError("Invalid input!");
            }
        }
    }

    private void manageMedicines() {
        boolean back = false;
        while (!back) {
            view.displayMedicineMenu();
            int choice = view.getChoice();

            try {
                switch (choice) {
                    case 1:
                        Medicine newMedicine = view.getMedicineInput();
                        if (medicineModel.addMedicine(newMedicine)) {
                            view.displayMessage("Medicine added successfully!");
                        }
                        break;
                    case 2:
                        int id = view.getMedicineId();
                        Medicine medicine = medicineModel.getMedicine(id);
                        view.displayMedicine(medicine);
                        break;
                    case 3:
                        view.displayMedicines(medicineModel.getAllMedicines());
                        break;
                    case 4:
                        Medicine updateMedicine = view.getMedicineUpdateInput();
                        if (medicineModel.updateMedicine(updateMedicine)) {
                            view.displayMessage("Medicine updated successfully!");
                        }
                        break;
                    case 5:
                        int deleteId = view.getMedicineId();
                        if (medicineModel.deleteMedicine(deleteId)) {
                            view.displayMessage("Medicine deleted successfully!");
                        }
                        break;
                    case 0:
                        back = true;
                        break;
                    default:
                        view.displayError("Invalid choice!");
                }
            } catch (SQLException e) {
                view.displayError(e.getMessage());
            } catch (Exception e) {
                view.displayError("Invalid input!");
            }
        }
    }

    private void processPrescription() {
        try {
            Prescription prescription = view.getPrescriptionInput();
            if (prescriptionModel.processPrescription(prescription)) {
                view.displayMessage("Prescription processed successfully!");
            }
        } catch (SQLException e) {
            view.displayError(e.getMessage());
        } catch (Exception e) {
            view.displayError("Invalid input!");
        }
    }

    private void cancelPrescription() {
        try {
            int prescriptionId = view.getPrescriptionId();
            if (prescriptionModel.cancelPrescription(prescriptionId)) {
                view.displayMessage("Prescription cancelled successfully!");
            }
        } catch (SQLException e) {
            view.displayError(e.getMessage());
        } catch (Exception e) {
            view.displayError("Invalid input!");
        }
    }

    private void viewInventoryReport() {
        try {
            view.displayMedicines(medicineModel.getAllMedicines());
        } catch (SQLException e) {
            view.displayError(e.getMessage());
        }
    }

    private void viewAllPrescriptions() {
        try {
            view.displayPrescriptions(prescriptionModel.getAllPrescriptions());
        } catch (SQLException e) {
            view.displayError(e.getMessage());
        }
    }
}
