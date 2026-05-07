import controller.*;

import repository.MedicineRepository;
import repository.UserRepository;
import service.MedicineService;
import service.OrderService;
import service.UserService;
import view.*;


public class Nalam{
    void main() {
        Nalam nalam=new Nalam();
        nalam.init();
    }

    public void init() {
        //View Initialize
        Appview appview=new Appview();
        UserView userview=new UserView();
        PharmacistView pharmacistView=new PharmacistView();
        MedicineView medicineView=new MedicineView();
        CustomerView customerView=new CustomerView();

        //Repository Initialize
        UserRepository userRepository=new UserRepository();
        MedicineRepository medicineRepository=new MedicineRepository();
        repository.OrderRepository orderRepository = new repository.OrderRepository();

        //service Initialize
        UserService userService=new UserService(userRepository);
        MedicineService medicineService=new MedicineService(medicineRepository);
        OrderService orderService=new OrderService(orderRepository);

        //controller Initialize
        UserController userController=new UserController(userview, userService);
        MedicineController medicineController=new MedicineController(medicineView, medicineService, customerView);
        OrderController orderController=new OrderController(orderService, medicineService, userview, customerView, pharmacistView);
        CustomerController customerController=new CustomerController(customerView, medicineController, orderController);
        PharmacistController pharmacistController=new PharmacistController(pharmacistView, medicineController, userController, orderController);
        AppController appController=new AppController(appview, userController, pharmacistController, customerController);

        appController.startApp();
    }
}