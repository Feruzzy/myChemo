package com.mychemo.services;

import com.mychemo.dtos.requests.AddDrugRequest;
import com.mychemo.dtos.requests.UpdateDrugRequest;

public interface DrugService {
    String addDrug(AddDrugRequest request);
    String deleteDrug(int id);
    String dispensedDrug(int drugId, int quantity, int patientId);
    String updateDrug(UpdateDrugRequest  request);
}
