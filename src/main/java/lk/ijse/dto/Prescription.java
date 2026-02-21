package lk.ijse.dto;

import java.time.LocalDateTime;

public class Prescription {
    private int id;
    private int patientId;
    private int medicineId;
    private LocalDateTime prescribedDate;

    public Prescription() {}

    public Prescription(int patientId, int medicineId) {
        this.patientId = patientId;
        this.medicineId = medicineId;
    }

    public Prescription(int id, int patientId, int medicineId, LocalDateTime prescribedDate) {
        this.id = id;
        this.patientId = patientId;
        this.medicineId = medicineId;
        this.prescribedDate = prescribedDate;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getPatientId() { return patientId; }
    public void setPatientId(int patientId) { this.patientId = patientId; }
    public int getMedicineId() { return medicineId; }
    public void setMedicineId(int medicineId) { this.medicineId = medicineId; }
    public LocalDateTime getPrescribedDate() { return prescribedDate; }
    public void setPrescribedDate(LocalDateTime prescribedDate) { this.prescribedDate = prescribedDate; }

    @Override
    public String toString() {
        return "Prescription[ID=" + id + ", PatientID=" + patientId + ", MedicineID=" + medicineId + ", Date=" + prescribedDate + "]";
    }
}