package controller;

import view.CustomerView;

public class CustomerController {
    private CustomerView customerView;
    private MedicineController medicineController;
    private OrderController orderController;
    public CustomerController(CustomerView customerView,  MedicineController medicineController, OrderController orderController) {
        this.customerView=customerView;
        this.medicineController=medicineController;
        this.orderController=orderController;
    }

    public void handleUserDashboard(long userId) {
        boolean isloggedin=true;
        while(isloggedin){
            int choice=customerView.showDashboard();
            switch (choice){
                case 1->handleBuyMedicine(userId);
                case 2->handleViewBuyMedicine(userId);
                case 3->handleSearchMedicine();
                case 4->isloggedin=false;
                default -> customerView.displayMessage("Invalid choice");
            }
        }
    }

    private void handleSearchMedicine() {
        medicineController.handleMedicineSearch();
    }

    private void handleViewBuyMedicine(long userId) {
        orderController.handleViewBuyMedicine(userId);
    }

    private void handleBuyMedicine(long userId) {
        orderController.handleBuyMedicine(userId);
    }
}
