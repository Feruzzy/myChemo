package com.mychemo.data.models;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.YearMonth;

@Data
public class Batch {

    private int id;
    private int quantityLeft;
    private int costPrice;
    private int purchasedQuantity;
    private LocalDate purchaseDate;
    private YearMonth expiryYearMonth;
    private int drugId;



}
