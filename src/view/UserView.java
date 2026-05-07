package view;

import model.Medicine;
import utils.ConsoleInput;
import model.User;

import java.util.List;
import java.util.Scanner;

public class UserView {
    private Scanner sc;

    public UserView() {
        sc= ConsoleInput.getScanner();
    }

    public User showRegisterForm() {
        User user = new User();
        System.out.println("-----------Registration Form-----------");

        System.out.println("Enter your name: ");
        user.setName(sc.nextLine());

        System.out.println("Enter your email: ");
        user.setEmail(sc.next());
        sc.nextLine();

        System.out.println("Enter your password: ");
        user.setPassword(sc.next());
        sc.nextLine();

        boolean isRole = true;
        while (isRole) {
            System.out.println("Enter your Role: ");
            System.out.println("""
                    1. Pharmacist
                    2. Customer""");

            if (sc.hasNextInt()) {
                int roleChoice = sc.nextInt();
                sc.nextLine();
                if (roleChoice == 1) {
                    user.setRole(User.Role.PHARMACIST);
                    isRole = false;
                } else if (roleChoice == 2) {
                    user.setRole(User.Role.CUSTOMER);
                    isRole = false;
                } else {
                    System.out.println("Invalid Input (Please choose 1 or 2)");
                }
            } else {
                System.out.println("Invalid Input (Please enter a number)");
                sc.next();
                sc.nextLine();
            }
        }

        return user;
    }

    public void displayMessage(String message) {
        System.out.println(message);
    }

    public boolean shouldTryAgain() {
        System.out.println("If you try again registration process. press (Y) else press (N)");
        String choice=sc.next();
        sc.nextLine();
        return choice.equalsIgnoreCase("y");
    }

    public boolean redirectLogin() {
        System.out.println("If you Login process. Press (Y) else press (N)");
        String choice=sc.next();
        sc.nextLine();
        return choice.equalsIgnoreCase("y");
    }

    public User loginForm() {
        User user = new User();
        System.out.println("-----------Login Form-----------");
        System.out.println("Enter your email: ");
        user.setEmail(sc.next());

        System.out.println("Enter your password: ");
        user.setPassword(sc.next());
        sc.nextLine();

        return user;
    }

    public void showAllUsers(List<User> userList) {
        System.out.println("------------Customer List------------");
        System.out.println();
        for(User user:userList){
            System.out.println("Customer Id: "+user.getId());
            System.out.println("Customer Name: "+user.getName());
            System.out.println("Customer Email: "+user.getEmail());
            System.out.println("Customer Role: "+user.getRole());
            System.out.println();
        }
    }
}
