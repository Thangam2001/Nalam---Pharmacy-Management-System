package dto;

public class OrderDetails {
    private long orderId;
    private long orderDate;
    private String customerName;
    private String medicineName;
    private String medicineDescription;
    private long quantity;
    private double orderPrice;

    public OrderDetails() {
    }

    public OrderDetails(long orderDate, String customerName, String medicineName, String medicineDescription, long quantity, double orderPrice) {
        this.orderDate = orderDate;
        this.customerName = customerName;
        this.medicineName = medicineName;
        this.medicineDescription = medicineDescription;
        this.quantity = quantity;
        this.orderPrice = orderPrice;
    }

    public long getOrderId() {
        return orderId;
    }

    public void setOrderId(long orderId) {
        this.orderId = orderId;
    }

    public long getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(long orderDate) {
        this.orderDate = orderDate;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getMedicineName() {
        return medicineName;
    }

    public void setMedicineName(String medicineName) {
        this.medicineName = medicineName;
    }

    public String getMedicineDescription() {
        return medicineDescription;
    }

    public void setMedicineDescription(String medicineDescription) {
        this.medicineDescription = medicineDescription;
    }

    public long getQuantity() {
        return quantity;
    }

    public void setQuantity(long quantity) {
        this.quantity = quantity;
    }

    public double getOrderPrice() {
        return orderPrice;
    }

    public void setOrderPrice(double orderPrice) {
        this.orderPrice = orderPrice;
    }
}
