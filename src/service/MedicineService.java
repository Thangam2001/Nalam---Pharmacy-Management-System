package service;

import exception.MedicineException;
import model.Medicine;
import repository.MedicineRepository;

import java.time.LocalDate;
import java.util.List;

public class MedicineService {
    private MedicineRepository medicineRepository;

    public MedicineService(MedicineRepository medicineRepository) {
        this.medicineRepository = medicineRepository;
    }

    public boolean validateMedicine(Medicine medicine) throws MedicineException {
        if (medicine == null) {
            throw new MedicineException("Medicine must not be null");
        }
        if (medicine.getMedicineName() == null || medicine.getMedicineName().isEmpty()) {
            throw new MedicineException("Medicine name must not be empty");
        }
        if (medicine.getDescription() == null || medicine.getDescription().isEmpty()) {
            throw new MedicineException("Medicine description must not be empty");
        }
        if (medicine.getPrice() < 0) {
            throw new MedicineException("Price must not be negative");
        }
        if (medicine.getStock() < 0) {
            throw new MedicineException("Stock must not be negative");
        }

        long expiryDateMillis = medicine.getExpiryDate();
        if (expiryDateMillis <= 0) {
            throw new MedicineException("Expiry date must be provided");
        }

        long currentMillis = System.currentTimeMillis();
        if (expiryDateMillis < currentMillis) {
            throw new MedicineException("Medicine has already expired!");
        }

        if (medicineAlreadyExist(medicine.getMedicineName(), medicine.getStock())) {
            throw new MedicineException("Medicine already exist. So, Medicine Stock Updated Successfully");
        }

        return true;
    }

    private boolean medicineAlreadyExist(String medicineName, long stock) {
        return medicineRepository.checkMedicineExist(medicineName, stock);
    }

    public boolean addMedicine(Medicine medicine, long pharmacistId) {
        return medicineRepository.save(medicine, pharmacistId);
    }

    public List<model.Medicine> getAllMedicines() {
        return medicineRepository.getAllMedicines();
    }

    public boolean validateUpdateMedicineStock(Medicine updateMedicine) throws MedicineException {
        if (updateMedicine == null) {
            throw new MedicineException("Medicine must not be null");
        }
        if (updateMedicine.getMedicineName() == null || updateMedicine.getMedicineName().isEmpty()) {
            throw new MedicineException("Medicine name must not be empty");
        }
        if (updateMedicine.getStock() < 0) {
            throw new MedicineException("Stock must not be negative");
        }

        return true;
    }

    public boolean updateStock(Medicine updateMedicine, long pharmacistId) {
        return medicineRepository.update(updateMedicine, pharmacistId);
    }

    public boolean validateDeleteMedicine(Medicine deleteMedicine) throws MedicineException {
        if (deleteMedicine == null) {
            throw new MedicineException("Medicine must not be null");
        }
        if (deleteMedicine.getMedicineName() == null || deleteMedicine.getMedicineName().isEmpty()) {
            throw new MedicineException("Medicine name must not be empty");
        }
        return true;
    }

    public boolean deleteMedicine(Medicine deleteMedicine, long pharmacistId) {
        return medicineRepository.delete(deleteMedicine, pharmacistId);
    }

    public List<Medicine> getAllMedicineById() {
        return medicineRepository.getAllMedicines();
    }

    public List<Medicine> getMedicinesByKeyword(String keyword) {
        return medicineRepository.getMedicinesByKeyword(keyword);
    }
}


