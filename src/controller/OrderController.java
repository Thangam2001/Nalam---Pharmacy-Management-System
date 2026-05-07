package controller;

import dto.OrderDetails;
import model.Medicine;
import model.Order;
import service.MedicineService;
import service.OrderService;
import view.CustomerView;
import view.PharmacistView;
import view.UserView;

import java.util.List;

public class OrderController {
    private OrderService orderService;
    private MedicineService medicineService;
    private UserView userView;
    private CustomerView customerView;
    private PharmacistView pharmacistView;

    public OrderController(OrderService orderService, MedicineService medicineService, UserView userView,CustomerView customerView, PharmacistView pharmacistView) {
        this.orderService = orderService;
        this.medicineService = medicineService;
        this.userView = userView;
        this.customerView = customerView;
        this.pharmacistView = pharmacistView;
    }

    public void handleBuyMedicine(long customerId) {
        List<Medicine> medicineList=medicineService.getAllMedicines();
        Order order=customerView.orderMedicineForm(medicineList, customerId);
        if(order == null){
            return;
        }
        if(orderService.placeOrder(order)) {
            userView.displayMessage("Order Placed");
        }else{
            userView.displayMessage("Order Not Placed");
        }
    }

    public void handleViewBuyMedicine(long userId) {
        List<Order> orderList = orderService.getBuyMedicine(userId);
        customerView.displayOrders(orderList);
    }

    public void handleViewOrders() {
        List<OrderDetails> orderList=orderService.getAllOrders();
        pharmacistView.showOrders(orderList);
    }
}
