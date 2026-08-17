package com.mychemo.data.models;

import lombok.Data;

import java.time.LocalDate;
import java.util.List;


@Data
public class Drug {
    private Long id;
    private String name;
    private String brand;
    private int sellingPrice;
    private List<Batch> batches;
    private int quantity;
    private String description;
    private LocalDate expiryDate;

}