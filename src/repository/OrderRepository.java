package repository;

import db.DBConnection;
import dto.OrderDetails;
import model.Medicine;
import model.Order;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OrderRepository {

    public boolean placeOrder(Order order) {
        String insertOrder = "INSERT INTO orders(customerId, medicineId, quantity, orderDate, orderPrice) VALUES (?,?,?,?,?)";
        String updateStockQuery = "UPDATE medicines SET stock = stock - ? WHERE medicineId = ?";

        Connection con = null;
        try {
            con = DBConnection.getCon();
            con.setAutoCommit(false);

            try (PreparedStatement statement = con.prepareStatement(insertOrder)) {
                statement.setLong(1, order.getCustomerId());
                statement.setLong(2, order.getMedicineId());
                statement.setInt(3, order.getQuantity());
                statement.setLong(4, order.getOrderDate());
                statement.setDouble(5, order.getOrderPrice());
                statement.executeUpdate();
            }

            try (PreparedStatement statement2 = con.prepareStatement(updateStockQuery)) {
                statement2.setInt(1, order.getQuantity());
                statement2.setLong(2, order.getMedicineId());
                statement2.executeUpdate();
            }

            con.commit();
            return true;

        } catch (SQLException e) {
            if (con != null) {
                try {
                    con.rollback();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
            e.printStackTrace();
            return false;
        } finally {
            if (con != null) {
                try {
                    con.setAutoCommit(true);
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public List<Order> getOrdersByCustomer(long customerId) {
        String getQuery = "SELECT * FROM orders WHERE customerId = ?";
        List<Order> orders = new ArrayList<>();
        try (Connection con = DBConnection.getCon();
             PreparedStatement statement = con.prepareStatement(getQuery)) {
            statement.setLong(1, customerId);
            try (ResultSet rs = statement.executeQuery()) {
                while (rs.next()) {
                    Order order = new Order();
                    order.setOrderId(rs.getLong("orderId"));
                    order.setCustomerId(rs.getLong("customerId"));
                    order.setMedicineId(rs.getLong("medicineId"));
                    order.setQuantity(rs.getInt("quantity"));
                    order.setOrderDate(rs.getLong("orderDate"));
                    order.setOrderPrice(rs.getDouble("orderPrice"));
                    orders.add(order);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return orders;
    }

    public List<OrderDetails> getAllOrders() {
        String  getQuery = "SELECT * FROM orders";
        List<OrderDetails> orderDetailsList = new ArrayList<>();
        try(Connection connection=DBConnection.getCon(); PreparedStatement statement= connection.prepareStatement(getQuery)){
            statement.execute();
            ResultSet rs = statement.executeQuery();


            while (rs.next()) {
                OrderDetails orderDetails = new OrderDetails();
                orderDetails.setOrderId(rs.getLong("orderId"));
                long customerId = rs.getLong("customerId");
                orderDetails.setCustomerName(getCustomerName(customerId));
                long medicineId = rs.getLong("medicineId");
                Medicine medicine = getMedicineDetails(medicineId);
                orderDetails.setMedicineName(medicine.getMedicineName());
                orderDetails.setMedicineDescription(medicine.getDescription());
                orderDetails.setOrderPrice(rs.getDouble("orderPrice"));
                orderDetails.setQuantity(rs.getInt("quantity"));
                orderDetails.setOrderDate(rs.getLong("orderDate"));
                orderDetailsList.add(orderDetails);
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return orderDetailsList;
    }

    private Medicine getMedicineDetails(long medicineId) {
        Medicine medicine = new Medicine();
        String getQuery = "SELECT medicineName,description FROM medicines WHERE medicineId = ?";
        try(Connection connection=DBConnection.getCon(); PreparedStatement statement= connection.prepareStatement(getQuery)){
            statement.setLong(1, medicineId);
            ResultSet rs = statement.executeQuery();
            while (rs.next()) {
                 medicine.setMedicineName(rs.getString("medicineName"));
                 medicine.setDescription(rs.getString("description"));
                 return medicine;
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return medicine;
    }

    private String getCustomerName(long customerId) {
        String getQuery = "SELECT name FROM users WHERE id = ?";
        try(Connection connection=DBConnection.getCon(); PreparedStatement statement= connection.prepareStatement(getQuery)){
            statement.setLong(1, customerId);
            ResultSet rs = statement.executeQuery();
            while (rs.next()) {
                return rs.getString("name");
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return "";
    }
}
