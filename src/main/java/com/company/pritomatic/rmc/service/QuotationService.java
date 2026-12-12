package com.company.pritomatic.rmc.service;

import com.company.pritomatic.rmc.dto.QuotationDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class QuotationService {

    private final RecipeService recipeService;

    public QuotationDTO calculate(QuotationDTO quotationDTO) {

        double grossRate = recipeService.calculateGrossRate(
                quotationDTO.getRecipe(), quotationDTO.getPumpStatus());

        quotationDTO.setStandardRate(grossRate);

        return quotationDTO;
    }
}
