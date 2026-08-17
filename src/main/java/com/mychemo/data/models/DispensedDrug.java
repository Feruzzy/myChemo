package com.mychemo.data.models;


import lombok.Data;

@Data
public class DispensedDrug {
    private int id;
    private Drug drug;
    private int quantity;
    private int totalPrice;
    private int batchId;


}
