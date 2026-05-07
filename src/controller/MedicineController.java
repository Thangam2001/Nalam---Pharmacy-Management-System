package controller;

import exception.MedicineException;
import model.Medicine;
import service.MedicineService;
import view.CustomerView;
import view.MedicineView;

import java.util.List;

public class MedicineController {
    private MedicineView medicineView;
    private MedicineService medicineService;
    private CustomerView customerView;

    public MedicineController(MedicineView medicineView, MedicineService medicineService, CustomerView customerView) {
        this.medicineView = medicineView;
        this.medicineService = medicineService;
        this.customerView = customerView;
    }

    public void handleAddMedicine(long pharmacistId) {
        boolean isMedicineAdded = false;
        while (!isMedicineAdded) {
            Medicine medicine = medicineView.addMedicineForm();
            try{
                if(medicineService.validateMedicine(medicine)){
                    boolean isAdded=medicineService.addMedicine(medicine, pharmacistId);
                    if(isAdded){
                        medicineView.displayMessage("Medicine added Successfully!");
                        isMedicineAdded=true;
                    }else{
                        medicineView.displayMessage("Medicine added Failed!");
                    }
                }
            }catch (MedicineException e){
                medicineView.displayMessage(e.getMessage());
                if(medicineView.shouldTryAgain()){
                    break;
                }
            }
        }

    }

    public void handleUpdateMedicineStock(long pharmacistId) {
        handleViewMedicine();
        boolean isMedicineUpdated = false;
        while (!isMedicineUpdated) {
            Medicine updateMedicine=medicineView.updateStockForm();
            try{
                if(medicineService.validateUpdateMedicineStock(updateMedicine)){
                    boolean isUpdated=medicineService.updateStock(updateMedicine,pharmacistId);
                    if(isUpdated){
                        medicineView.displayMessage("Medicine Stock updated Successfully!");
                        isMedicineUpdated=true;
                    }else{
                        medicineView.displayMessage("Medicine Stock updated Failed!");
                    }
                }
            }catch (MedicineException e){
                medicineView.displayMessage(e.getMessage());
                if(medicineView.shouldTryAgain()){
                    break;
                }
            }
        }
    }

    public void handleDeleteMedicine(long pharmacistId) {
        handleViewMedicine();
        boolean isMedicineDeleted = false;
        while (!isMedicineDeleted) {
            Medicine deleteMedicine=medicineView.deleteMedicineForm();
            try{
                if(medicineService.validateDeleteMedicine(deleteMedicine)){
                    boolean isDeleted=medicineService.deleteMedicine(deleteMedicine,pharmacistId);
                    if(isDeleted){
                        medicineView.displayMessage("Medicine deleted Successfully!");
                        isMedicineDeleted=true;
                    }else{
                        medicineView.displayMessage("Medicine deleted Failed!");
                    }
                }
            }catch (MedicineException e){
                medicineView.displayMessage(e.getMessage());
                if(medicineView.shouldTryAgain()){
                    break;
                }
            }
        }
    }

    public void handleViewMedicine() {
        List<Medicine> medicineList=medicineService.getAllMedicineById();
        medicineView.showMedicineList(medicineList);
    }

    public void handleMedicineSearch() {
        try{
            String keyword=customerView.searchMedicineForm();
            Medicine medicine=new Medicine();
            medicine.setMedicineName(keyword);
            if(medicineService.validateDeleteMedicine(medicine)){
                List<Medicine> medicineList=medicineService.getMedicinesByKeyword(keyword);
                medicineView.showMedicineList(medicineList);
            }else{
                medicineView.displayMessage("Medicine Search Failed!");
            }
        }catch (MedicineException e){
            medicineView.displayMessage(e.getMessage());
        }
    }
}
