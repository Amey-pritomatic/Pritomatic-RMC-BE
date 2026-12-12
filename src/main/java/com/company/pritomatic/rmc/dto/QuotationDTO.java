package com.company.pritomatic.rmc.dto;

import com.company.pritomatic.rmc.entity.Recipe;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class QuotationDTO {

    private Long id;
    private String quoteNo;
    private String mixCode;
    private String type;
    private LocalDate date;
    private String customerName;
    private String siteName;
    private String pumpStatus;
    private String grade;
    private Recipe recipe;
    private Double standardRate;
}
