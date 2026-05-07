package view;

import model.Medicine;
import utils.ConsoleInput;

import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

public class MedicineView {
    private Scanner sc;

    public MedicineView() {
        sc = ConsoleInput.getScanner();
    }

    public Medicine addMedicineForm() {
        Medicine medicine = new Medicine();
        System.out.println("----------Add Medicine Form----------");
        System.out.println();
        System.out.println("Medicine Name: ");
        medicine.setMedicineName(sc.next());
        sc.nextLine();

        System.out.println("Medicine Description: ");
        medicine.setDescription(sc.nextLine());

        System.out.println("Medicine Price: ");
        medicine.setPrice(sc.nextDouble());

        System.out.println("Medicine Expiry Date (dd-MM-yyyy): ");
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

        while (true) {
            try {
                String expiryDateInput = sc.next();
                sc.nextLine();
                LocalDate date =
                        LocalDate.parse(expiryDateInput, formatter);
                long expiryDate =
                        date.atStartOfDay(ZoneId.systemDefault())
                                .toInstant()
                                .toEpochMilli();

                medicine.setExpiryDate(expiryDate);
                break;
            } catch (Exception e) {
                System.out.println("Invalid format! Please enter date as dd-MM-yyyy:");
            }
        }

        System.out.println("Medicine Stock Quantity: ");
        medicine.setStock(sc.nextLong());

        return medicine;
    }

    public void displayMessage(String message) {
        System.out.println(message);
    }

    public boolean shouldTryAgain() {
        System.out.println("If you try again Medicine added process. press (Y) else press (N)");
        String choice=sc.next();
        sc.nextLine();
        return !choice.equalsIgnoreCase("y");
    }

    public Medicine updateStockForm() {
        Medicine medicine = new Medicine();
        System.out.println("----------Update Medicine Form----------");
        System.out.println();
        System.out.println("Medicine Name: ");
        medicine.setMedicineName(sc.next());
        sc.nextLine();

        System.out.println("Enter Medicine New Stock Quantity: ");
        medicine.setStock(sc.nextLong());
        sc.nextLine();
        return medicine;
    }

    public Medicine deleteMedicineForm() {
        Medicine medicine = new Medicine();
        System.out.println("----------Delete Medicine Form----------");
        System.out.println();
        System.out.println("Medicine Name: ");
        medicine.setMedicineName(sc.next());
        sc.nextLine();
        return medicine;
    }

    public void showMedicineList(List<Medicine> medicineList) {
        System.out.println("------------Medicine List------------");
        System.out.println();
        for(Medicine medicine:medicineList){
            System.out.println("Medicine Id: "+medicine.getMedicineId());
            System.out.println("Medicine Name: "+medicine.getMedicineName());
            System.out.println("Medicine Description: "+medicine.getDescription());
            System.out.println("Medicine Stock Quantity: "+medicine.getStock());
            System.out.println("Medicine Price: "+medicine.getPrice());
            //how to convert long to date
            System.out.println("Medicine Expiry Date: "+ new java.util.Date(medicine.getExpiryDate()));
            System.out.println();
        }
    }
}
