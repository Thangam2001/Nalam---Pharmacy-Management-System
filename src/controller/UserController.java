package controller;

import exception.UserException;
import model.User;
import service.UserService;
import view.UserView;

import java.util.List;

public class UserController {
    private UserView userView;
    private UserService userService;

    public UserController(UserView userView, UserService userService) {
        this.userView = userView;
        this.userService = userService;
    }

    public void handleRegistration() {
        boolean isRegistered = false;
        while (!isRegistered) {
            User user = userView.showRegisterForm();
            try {
                if (userService.isValidUser(user)) {
                    boolean isAdded = userService.addUser(user);
                    if (isAdded) {
                        userView.displayMessage("User Registered Successfully! Please login to continue.");
                        if(userView.redirectLogin()){
                            handleLogin();
                        }else{
                            userView.displayMessage("Redirecting Home page....");
                            break;
                        }
                    } else {
                        userView.displayMessage("Registration failed due to a database error.");
                        break;
                    }
                }
            } catch (UserException e) {
                userView.displayMessage("Registration Error: " + e.getMessage());
                if (!userView.shouldTryAgain()) {
                    break;
                }
            }
        }
    }

    public User handleLogin() {
        User user=userView.loginForm();
        try{
            if(userService.validCredentials(user)){
                userView.displayMessage("Login Successfully!");
                return userService.getUserDetails(user.getEmail());
            }
        }catch (UserException e){
            userView.displayMessage("Login Error: " + e.getMessage());
        }
        return null;
    }
    
    public void viewAllUser() {
        List<User> userList=userService.getAllUser();
        userView.showAllUsers(userList);
    }
}
