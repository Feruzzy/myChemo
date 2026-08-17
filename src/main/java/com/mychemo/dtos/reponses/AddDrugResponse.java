package com.mychemo.dtos.reponses;


import lombok.Data;

@Data
public class AddDrugResponse {
    private String brand;
    private int totalDrugsAvailable;
    private String drugName;
    private int totalDrugsAdded;
    private int batchId;

}
