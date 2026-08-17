package com.mychemo.services;

import com.mychemo.data.models.Drug;
import com.mychemo.data.repositories.DrugRepository;
import com.mychemo.dtos.requests.AddDrugRequest;
import com.mychemo.dtos.requests.UpdateDrugRequest;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class DrugServiceImpl implements DrugService {

    private final DrugRepository drugRepository;

    public DrugServiceImpl(DrugRepository drugRepository) {
        this.drugRepository = drugRepository;
    }

    @Override
    public String addDrug(AddDrugRequest request) {
        if (request == null || request.getDrugName() == null || request.getDrugName().trim().isEmpty()) {
            return "Invalid drug details";
        }

        Drug drug = new Drug();
        drug.setName(request.getDrugName());
        drug.setQuantity(request.getQuantity());
        drug.setBrand(request.getBrand());
        drug.setSellingPrice(request.getCost());

        drugRepository.save(drug);
        return "Drug added successfully";
    }

    @Override
    public String deleteDrug(int id) {
        String idString = String.valueOf(id);
        if (!drugRepository.existsById(idString)) {
            return "Drug not found";
        }

        drugRepository.deleteById(idString);
        return "Drug deleted successfully";
    }

    @Override
    public String dispensedDrug(int drugId, int quantity, int patientId) {
        Optional<Drug> drugOptional = drugRepository.findById(String.valueOf(drugId));
        if (drugOptional.isEmpty()) {
            return "Drug not found";
        }

        return "Drug dispensed successfully";
    }

    @Override
    public String updateDrug(UpdateDrugRequest request) {
        if (request == null) {
            return "Invalid update request";
        }

        Optional<Drug> existingDrugOptional = drugRepository.findById(String.valueOf(request.getId()));
        if (existingDrugOptional.isEmpty()) {
            return "Drug not found";
        }

        Drug existingDrug = existingDrugOptional.get();
        existingDrug.setName(request.getName());
        existingDrug.setDescription(request.getDescription());
        existingDrug.setBrand(request.getBrand());
        existingDrug.setSellingPrice(request.getPrice());
        existingDrug.setExpiryDate(request.getExpiryDate());

        drugRepository.save(existingDrug);
        return "Drug updated successfully";
    }
}
