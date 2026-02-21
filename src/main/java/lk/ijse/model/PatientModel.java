package lk.ijse.model;

import lk.ijse.dto.Patient;
import lk.ijse.util.CrudUtil;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PatientModel {

    public boolean addPatient(Patient patient) throws SQLException {
        return CrudUtil.execute(
                "INSERT INTO patients (name, contact) VALUES (?, ?)",
                patient.getName(),
                patient.getContact()
        );
    }

    public Patient getPatient(int id) throws SQLException {
        ResultSet rs = CrudUtil.execute("SELECT * FROM patients WHERE id = ?", id);
        if (rs.next()) {
            return new Patient(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("contact")
            );
        }
        return null;
    }

    public List<Patient> getAllPatients() throws SQLException {
        List<Patient> patients = new ArrayList<>();
        ResultSet rs = CrudUtil.execute("SELECT * FROM patients");
        while (rs.next()) {
            patients.add(new Patient(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("contact")
            ));
        }
        return patients;
    }

    public boolean updatePatient(Patient patient) throws SQLException {
        return CrudUtil.execute(
                "UPDATE patients SET name = ?, contact = ? WHERE id = ?",
                patient.getName(),
                patient.getContact(),
                patient.getId()
        );
    }

    public boolean deletePatient(int id) throws SQLException {
        return CrudUtil.execute("DELETE FROM patients WHERE id = ?", id);
    }
}
