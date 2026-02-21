package lk.ijse.model;

import lk.ijse.dto.Medicine;
import lk.ijse.util.CrudUtil;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MedicineModel {

    public boolean addMedicine(Medicine medicine) throws SQLException {
        return CrudUtil.execute(
                "INSERT INTO medicines (name, unit_price, stock_quantity) VALUES (?, ?, ?)",
                medicine.getName(),
                medicine.getUnitPrice(),
                medicine.getStockQuantity()
        );
    }

    public Medicine getMedicine(int id) throws SQLException {
        ResultSet rs = CrudUtil.execute("SELECT * FROM medicines WHERE id = ?", id);
        if (rs.next()) {
            return new Medicine(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getBigDecimal("unit_price"),
                    rs.getInt("stock_quantity")
            );
        }
        return null;
    }

    public List<Medicine> getAllMedicines() throws SQLException {
        List<Medicine> medicines = new ArrayList<>();
        ResultSet rs = CrudUtil.execute("SELECT * FROM medicines");
        while (rs.next()) {
            medicines.add(new Medicine(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getBigDecimal("unit_price"),
                    rs.getInt("stock_quantity")
            ));
        }
        return medicines;
    }

    public boolean updateMedicine(Medicine medicine) throws SQLException {
        return CrudUtil.execute(
                "UPDATE medicines SET name = ?, unit_price = ?, stock_quantity = ? WHERE id = ?",
                medicine.getName(),
                medicine.getUnitPrice(),
                medicine.getStockQuantity(),
                medicine.getId()
        );
    }

    public boolean deleteMedicine(int id) throws SQLException {
        return CrudUtil.execute("DELETE FROM medicines WHERE id = ?", id);
    }
}