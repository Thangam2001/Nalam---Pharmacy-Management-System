package view;

import model.Medicine;
import model.Order;
import utils.ConsoleInput;

import java.util.List;
import java.util.Scanner;

public class CustomerView {
    private Scanner sc;

    public CustomerView() {
        sc = ConsoleInput.getScanner();
    }

    public int showDashboard() {
        System.out.println("---------Welcome to Customer Dashboard---------");
        System.out.println();
        System.out.println("""
                1. Buy Medicine
                2. View Buy Medicine List
                3. Search Medicine
                4. Logout""");

        System.out.println("Please select an option: ");
        while (!sc.hasNextInt()) {
            System.out.println("Invalid input. Enter a number (1-4): ");
            sc.next();
        }
        return sc.nextInt();
    }

    public void displayMessage(String message) {
        System.out.println(message);
    }

    public Order medicineBuyForm() {
        Order order = new Order();


        return order;
    }

    public Order orderMedicineForm(List<Medicine> medicineList, long customerId) {
        Order order = new Order();

        if (medicineList.isEmpty()) {
            System.out.println("No medicines available in stock.");
        }
        System.out.println("---------Available Medicines-------");

        for (int i = 0; i < medicineList.size(); i++) {
            Medicine m = medicineList.get(i);

            System.out.println((i + 1) + ". " + m.getMedicineName() + " | Price:" + m.getPrice() + " | Stock:" + m.getStock());
        }
        System.out.println("Enter Medicine number to buy: ");
        int choice = sc.nextInt();
        while (choice < 1 || choice > medicineList.size()) {
            System.out.println("Invalid input. Enter a number (1-4): ");
            choice = sc.nextInt();
        }

        Medicine medicine = medicineList.get(choice - 1);
        if(medicine.getStock()==0){
            System.out.println("Medicine is out of stock.");
            return null;
        }
        int quantity = 0;
        boolean validQuantity = false;
        while (!validQuantity) {
            System.out.println("Enter Quantity: ");
            if (sc.hasNextInt()) {
                quantity = sc.nextInt();
                if (quantity <= 0) {
                    System.out.println("Invalid Quantity (must be greater than 0).");
                } else if (quantity > medicine.getStock()) {
                    System.out.println("Insufficient stock! Available: " + medicine.getStock());
                } else {
                    validQuantity = true;
                }
            } else {
                System.out.println("Please enter a valid number.");
                sc.next();
            }
        }

        double totalAmount = medicine.getPrice() * quantity;
        System.out.println("Total amount to buy: " + totalAmount);
        System.out.println("Confirm purchase? (Y/N): ");
        String confirmPurchase = sc.next();
        if (confirmPurchase.equalsIgnoreCase("Y")) {
            order.setMedicineId(medicine.getMedicineId());
            order.setQuantity(quantity);
            order.setCustomerId(customerId);
            order.setOrderDate(System.currentTimeMillis());
            order.setOrderPrice(totalAmount);
            return order;
        }
        return null;
    }

    public void displayOrders(List<Order> orderList) {
        if (orderList.isEmpty()) {
            System.out.println("No orders found.");
            return;
        }
        System.out.println("---------Your Orders-------");
        for (Order order : orderList) {
            System.out.println("Order ID: " + order.getOrderId() +
                    " | Medicine ID: " + order.getMedicineId() +
                    " | Quantity: " + order.getQuantity() +
                    " | Total Price: " + order.getOrderPrice() +
                    " | Date: " + new java.util.Date(order.getOrderDate()));
        }
    }

    public String searchMedicineForm() {
        System.out.println("---------Search Medicine Details-------");
        System.out.println();
        System.out.println("Enter Medicine name to search: ");
        String medicineName = sc.next();
        sc.nextLine();
        return medicineName;
    }
}
