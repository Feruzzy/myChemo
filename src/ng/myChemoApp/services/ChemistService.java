package ng.myChemo.services;

import java.util.List;
public interface ChemistService {
    String addDrug(String name, String description, String brand, int price);
    String deleteDrug(int id);
    String dispenseDrug(int drugId, int quantity, int patientId);
    String updateDrug(int id, String name, String description, String brand, int price, String expiryDate);
}
