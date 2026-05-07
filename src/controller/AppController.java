package controller;

import model.User;
import view.Appview;

public class AppController {
    private Appview appview;
    private UserController userController;
    private PharmacistController pharmacistController;
    private CustomerController customerController;

    public AppController(Appview appview, UserController userController, PharmacistController pharmacistController, CustomerController customerController) {
        this.appview = appview;
        this.userController = userController;
        this.pharmacistController = pharmacistController;
        this.customerController = customerController;
    }

    public void startApp(){
        boolean isRunning = true;
        while (isRunning) {
            int choice = appview.showMenu();
            switch (choice) {
                case 1 -> userController.handleRegistration();
                case 2 -> {
                    User userData = userController.handleLogin();
                    if (userData != null) {
                        if (userData.getRole().name().equals("PHARMACIST")) {
                            pharmacistController.init(userData.getId());
                        } else {
                            customerController.handleUserDashboard(userData.getId());
                        }
                    }
                }
                case 3 -> {
                    appview.displayMessage("Thank you for Using Nalam!");
                    isRunning = false;
                }
                default -> appview.displayMessage("Invalid choice!");
            }
        }
    }
}
