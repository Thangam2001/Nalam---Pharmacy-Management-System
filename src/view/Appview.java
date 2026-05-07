package view;

import utils.ConsoleInput;

import java.util.Scanner;

public class Appview {
    private Scanner sc;

    public Appview(){
        this.sc= ConsoleInput.getScanner();
    }

    public int showMenu() {
        System.out.println("------------Welcome To Nalam Pharmacy------------");
        System.out.println("""
                1.Register
                2.Login
                3.Exit
                """);
        System.out.println("Choose your choice:");
        while (!sc.hasNextInt()) {
            System.out.println("Invalid choice (Choose your choice into (1 to 3)");
            sc.next();
        }
        int choice = sc.nextInt();
        sc.nextLine();
        return choice;
    }

    public void displayMessage(String message) {
        System.out.println(message);
    }
}
