package com.mychemo.data.models;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;



@Data
public class DispensedDrugs {

    private Long id;
    private List<DispensedDrug> dispensedDrugs;
    private LocalDateTime dispensedDateTime;
    private User dispenedBy;

}
