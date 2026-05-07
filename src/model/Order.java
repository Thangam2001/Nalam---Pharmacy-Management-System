package model;

public class Order {
    private long orderId;
    private long medicineId;
    private int quantity;
    private long customerId;
    private long orderDate;
    private double orderPrice;

    public Order() {
    }

    public Order(long medicineId, int quantity, long customerId, long orderDate, double orderPrice) {
        this.medicineId = medicineId;
        this.quantity = quantity;
        this.customerId = customerId;
        this.orderDate = orderDate;
        this.orderPrice = orderPrice;
    }

    public long getOrderId() {
        return orderId;
    }

    public void setOrderId(long orderId) {
        this.orderId = orderId;
    }

    public long getMedicineId() {
        return medicineId;
    }

    public void setMedicineId(long medicineId) {
        this.medicineId = medicineId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(long customerId) {
        this.customerId = customerId;
    }

    public long getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(long orderDate) {
        this.orderDate = orderDate;
    }

    public double getOrderPrice() {
        return orderPrice;
    }

    public void setOrderPrice(double orderPrice) {
        this.orderPrice = orderPrice;
    }
}
