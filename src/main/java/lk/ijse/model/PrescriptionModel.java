package lk.ijse.model;

import lk.ijse.dto.Medicine;
import lk.ijse.dto.Prescription;
import lk.ijse.db.DBConnection;
import lk.ijse.util.CrudUtil;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PrescriptionModel {
    private MedicineModel medicineModel = new MedicineModel();

    public boolean processPrescription(Prescription prescription) throws SQLException {
        Connection conn = DBConnection.getInstance().getConnection();
        conn.setAutoCommit(false);

        try {
            // Check stock
            Medicine medicine = medicineModel.getMedicine(prescription.getMedicineId());
            if (medicine == null) {
                throw new SQLException("Medicine not found");
            }
            if (medicine.getStockQuantity() < 1) {
                throw new SQLException("Insufficient stock");
            }

            // Decrement stock
            boolean stockUpdated = CrudUtil.execute(
                    "UPDATE medicines SET stock_quantity = stock_quantity - 1 WHERE id = ?",
                    prescription.getMedicineId()
            );

            // Save prescription
            boolean prescriptionSaved = CrudUtil.execute(
                    "INSERT INTO prescriptions (patient_id, medicine_id) VALUES (?, ?)",
                    prescription.getPatientId(),
                    prescription.getMedicineId()
            );

            if (stockUpdated && prescriptionSaved) {
                conn.commit();
                return true;
            } else {
                conn.rollback();
                return false;
            }
        } catch (SQLException e) {
            conn.rollback();
            throw e;
        } finally {
            conn.setAutoCommit(true);
        }
    }

    public boolean cancelPrescription(int prescriptionId) throws SQLException {
        Connection conn = DBConnection.getInstance().getConnection();
        conn.setAutoCommit(false);

        try {
            // Get prescription
            Prescription prescription = getPrescription(prescriptionId);
            if (prescription == null) {
                throw new SQLException("Prescription not found");
            }

            // Increment stock
            boolean stockUpdated = CrudUtil.execute(
                    "UPDATE medicines SET stock_quantity = stock_quantity + 1 WHERE id = ?",
                    prescription.getMedicineId()
            );

            // Delete prescription
            boolean prescriptionDeleted = CrudUtil.execute(
                    "DELETE FROM prescriptions WHERE id = ?",
                    prescriptionId
            );

            if (stockUpdated && prescriptionDeleted) {
                conn.commit();
                return true;
            } else {
                conn.rollback();
                return false;
            }
        } catch (SQLException e) {
            conn.rollback();
            throw e;
        } finally {
            conn.setAutoCommit(true);
        }
    }

    public Prescription getPrescription(int id) throws SQLException {
        ResultSet rs = CrudUtil.execute("SELECT * FROM prescriptions WHERE id = ?", id);
        if (rs.next()) {
            return new Prescription(
                    rs.getInt("id"),
                    rs.getInt("patient_id"),
                    rs.getInt("medicine_id"),
                    rs.getTimestamp("prescribed_date").toLocalDateTime()
            );
        }
        return null;
    }

    public List<Prescription> getAllPrescriptions() throws SQLException {
        List<Prescription> prescriptions = new ArrayList<>();
        ResultSet rs = CrudUtil.execute("SELECT * FROM prescriptions");
        while (rs.next()) {
            prescriptions.add(new Prescription(
                    rs.getInt("id"),
                    rs.getInt("patient_id"),
                    rs.getInt("medicine_id"),
                    rs.getTimestamp("prescribed_date").toLocalDateTime()
            ));
        }
        return prescriptions;
    }
}
