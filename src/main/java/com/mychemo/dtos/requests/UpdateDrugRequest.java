package com.mychemo.dtos.requests;

import lombok.Data;

import java.time.LocalDate;

@Data
public class UpdateDrugRequest {
    private int id;
    private String brand;
    private String name;
    private String description;
    private int price;
    private LocalDate expiryDate;

}
