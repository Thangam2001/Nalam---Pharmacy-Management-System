package model;

public class Medicine {
    private long medicineId;
    private String medicineName;
    private String description;
    private double price;
    private long expiryDate;
    private long stock;

    public Medicine(){
    }

    public Medicine(String medicineName, String description, double price, long expiryDate, long stock) {
        this.medicineName = medicineName;
        this.description = description;
        this.price = price;
        this.expiryDate = expiryDate;
        this.stock = stock;
    }

    public long getMedicineId() {
        return medicineId;
    }

    public void setMedicineId(long medicineId) {
        this.medicineId = medicineId;
    }

    public String getMedicineName() {
        return medicineName;
    }

    public void setMedicineName(String medicineName) {
        this.medicineName = medicineName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public long getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(long expiryDate) {
        this.expiryDate = expiryDate;
    }

    public long getStock() {
        return stock;
    }

    public void setStock(long stock) {
        this.stock = stock;
    }
}
