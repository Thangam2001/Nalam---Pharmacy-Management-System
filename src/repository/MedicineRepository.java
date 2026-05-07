package repository;

import db.DBConnection;
import model.Medicine;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MedicineRepository {
    public boolean checkMedicineExist(String medicineName, long stock) {
        String query = "SELECT * FROM medicines WHERE medicineName = ?";
        try(Connection con = DBConnection.getCon(); PreparedStatement statement=con.prepareStatement(query)){
            statement.setString(1, medicineName);
            ResultSet rs=statement.executeQuery();

            if(rs.next()){
                long medicineId=rs.getLong("medicineId");

                String updateQuery="UPDATE medicines SET stock=stock+? WHERE medicineId=?";
                try(Connection con1 = DBConnection.getCon(); PreparedStatement statement1=con1.prepareStatement(updateQuery)){
                    statement1.setLong(1, stock);
                    statement1.setLong(2, medicineId);
                    int affected=statement1.executeUpdate();
                    if(affected==1){
                        return true;
                    }
                }
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return false;
    }

    public boolean save(Medicine medicine, long pharmacistId) {
        String insertQuery="INSERT INTO medicines (medicineName,pharmacistId, description, price, expiryDate, stock) VALUES (?,?,?,?,?,?)";

        try(Connection connection=DBConnection.getCon(); PreparedStatement statement= connection.prepareStatement(insertQuery)){
            statement.setString(1, medicine.getMedicineName());
            statement.setLong(2, pharmacistId);
            statement.setString(3, medicine.getDescription());
            statement.setDouble(4, medicine.getPrice());
            statement.setLong(5, medicine.getExpiryDate());
            statement.setLong(6, medicine.getStock());
            int affected=statement.executeUpdate();
            if(affected==1){
                return true;
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return false;
    }

    public boolean update(Medicine updateMedicine, long pharmacistId) {
        String updateQuery="UPDATE medicines SET stock=stock+? WHERE medicineName=? AND pharmacistId=?";
        try(Connection connection=DBConnection.getCon(); PreparedStatement statement=connection.prepareStatement(updateQuery)){
            statement.setLong(1, updateMedicine.getStock());
            statement.setString(2, updateMedicine.getMedicineName());
            statement.setLong(3, pharmacistId);
            int affected=statement.executeUpdate();
            if(affected==1){
                return true;
            }

        }catch (SQLException e){
            e.printStackTrace();
        }
        return false;
    }

    public boolean delete(Medicine deleteMedicine, long pharmacistId) {
        String deleteQuery="DELETE FROM medicines WHERE medicineName=? AND pharmacistId=?";
        try(Connection connection=DBConnection.getCon(); PreparedStatement statement=connection.prepareStatement(deleteQuery)){
            statement.setString(1, deleteMedicine.getMedicineName());
            statement.setLong(2, pharmacistId);
            int affected=statement.executeUpdate();
            if(affected==1){
                return true;
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return false;
    }

    public List<Medicine> getAllMedicines() {
        List<Medicine> medicineList=new ArrayList<>();
        String getQuery="SELECT * FROM medicines";
        try(Connection connection=DBConnection.getCon(); PreparedStatement statement=connection.prepareStatement(getQuery)){
            ResultSet rs=statement.executeQuery();
            while(rs.next()){
                Medicine medicine=new Medicine();
                medicine.setMedicineId(rs.getLong("medicineId"));
                medicine.setMedicineName(rs.getString("medicineName"));
                medicine.setDescription(rs.getString("description"));
                medicine.setPrice(rs.getDouble("price"));
                medicine.setExpiryDate(rs.getLong("expiryDate"));
                medicine.setStock(rs.getLong("stock"));
                medicineList.add(medicine);
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return medicineList;
    }

    public List<Medicine> getMedicinesByKeyword(String keyword) {
        List<Medicine> medicineList=new ArrayList<>();
        String searchQuery="SELECT * FROM medicines WHERE medicineName LIKE ?";
        try(Connection con=DBConnection.getCon(); PreparedStatement statement= con.prepareStatement(searchQuery)){
            statement.setString(1, "%" + keyword + "%" );
            ResultSet rs=statement.executeQuery();
            while(rs.next()){
                Medicine medicine=new Medicine();
                medicine.setMedicineName(rs.getString("medicineName"));
                medicine.setDescription(rs.getString("description"));
                medicine.setPrice(rs.getDouble("price"));
                medicine.setExpiryDate(rs.getLong("expiryDate"));
                medicine.setStock(rs.getLong("stock"));
                medicineList.add(medicine);
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return  medicineList;
    }
}
