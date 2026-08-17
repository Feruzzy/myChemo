package com.mychemo.services;

import com.mychemo.dtos.requests.AddDrugRequest;
import com.mychemo.dtos.requests.UpdateDrugRequest;

import java.time.LocalDate;

public class ChemistServiceImpl implements ChemistService {
    private final DrugService drugService;

    public ChemistServiceImpl(DrugService drugService) {
        this.drugService = drugService;
    }


    @Override
    public String addDrug(String drugName, int quantity, String brand, int cost, LocalDate expiryDate, String chemistName) {
        AddDrugRequest request = new AddDrugRequest();
        request.setDrugName(drugName);
        request.setQuantity(quantity);
        request.setBrand(brand);
        request.setCost(cost);
        request.setExpiryDate(expiryDate);
        request.setChemistName(chemistName);

        return drugService.addDrug(request);

    }

    @Override
    public String deleteDrug(int id) {
        return drugService.deleteDrug(id);
    }

    @Override
    public String dispenseDrug(int drugId, int quantity, int patientId) {
        return drugService.dispensedDrug(drugId, quantity, patientId);
    }



    @Override
    public String updateDrug(int id, String name, String description, String brand, int price, LocalDate expiryDate) {
        UpdateDrugRequest request = new UpdateDrugRequest();
        request.setId(id);
        request.setName(name);
        request.setDescription(description);
        request.setBrand(brand);
        request.setPrice(price);
        request.setExpiryDate(expiryDate);
        return drugService.updateDrug(request);
    }



}
