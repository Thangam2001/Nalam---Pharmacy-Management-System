package controller;

import model.Order;
import view.PharmacistView;

public class PharmacistController {
    private PharmacistView pharmacistView;
    private MedicineController medicineController;
    private UserController userController;
    private OrderController orderController;

    public PharmacistController(PharmacistView pharmacistView, MedicineController medicineController, UserController userController, OrderController orderController) {
        this.pharmacistView=pharmacistView;
        this.medicineController=medicineController;
        this.userController=userController;
        this.orderController=orderController;
    }

    public void init(long pharmacistId) {
        boolean isloggedin=true;
        while(isloggedin){
            int choice=pharmacistView.showDashboard();
            switch (choice){
                case 1-> medicineController.handleAddMedicine(pharmacistId);

                case 2->medicineController.handleUpdateMedicineStock(pharmacistId);

                case 3->medicineController.handleDeleteMedicine(pharmacistId);

                case 4->medicineController.handleViewMedicine();

                case 5->orderController.handleViewOrders();

                case 6->userController.viewAllUser();

                case 7-> isloggedin=false;

                default -> System.out.println("Invalid choice");
            }
        }
    }
}
