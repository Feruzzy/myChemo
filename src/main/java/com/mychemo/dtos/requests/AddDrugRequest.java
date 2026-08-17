package com.mychemo.dtos.requests;

import lombok.Data;

import java.time.LocalDate;


@Data
public class AddDrugRequest {
    private String brand;
    private int cost;
    private String drugName;
    private int quantity;
    private LocalDate expiryDate;
    private String chemistName;

}
