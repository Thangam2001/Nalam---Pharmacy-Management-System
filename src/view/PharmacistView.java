package view;

import dto.OrderDetails;
import utils.ConsoleInput;

import java.util.List;
import java.util.Scanner;

public class PharmacistView {
    private Scanner sc;

    public PharmacistView() {
        sc= ConsoleInput.getScanner();
    }

    public int showDashboard() {
        System.out.println("---------Welcome to Pharmacist Dashboard---------");
        System.out.println();
        System.out.println("""
                1. Add Medicine
                2. Update Medicine Stock
                3. Delete Medicine Stock
                4. View Medicine Stocks
                5. View Orders
                6. View Users
                7. Logout""");

        System.out.println("Please select an option: ");
        while(!sc.hasNextInt()){
            System.out.println("Invalid input. Enter a number (1-7): ");
            sc.next();
        }
        return sc.nextInt();
    }

    public void showOrders(List<OrderDetails> orderList) {
        System.out.println("---------Orders List---------");
        for(OrderDetails order:orderList){
            System.out.println("Order Id: "+order.getOrderId());
            System.out.println("Order Date: "+order.getOrderDate());
            System.out.println("Customer Name: "+order.getCustomerName());
            System.out.println("Medicine Name: "+order.getMedicineName());
            System.out.println("Medicine Description: "+order.getMedicineDescription());
            System.out.println("Buying Quantity: "+order.getQuantity());
            System.out.println("Order Price: "+order.getOrderPrice());
            System.out.println();
        }
    }
}
