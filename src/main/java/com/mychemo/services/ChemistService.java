package com.mychemo.services;

import java.time.LocalDate;

public interface ChemistService {
    String addDrug(String drugName, int quantity, String brand, int cost, LocalDate expiryDate, String chemistName);

    String deleteDrug(int id);
    String dispenseDrug(int drugId, int quantity, int patientId);
    String updateDrug(int id, String name, String description, String brand, int price, LocalDate expiryDate);
}
