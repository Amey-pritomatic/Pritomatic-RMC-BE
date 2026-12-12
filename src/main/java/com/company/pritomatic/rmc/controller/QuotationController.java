package com.company.pritomatic.rmc.controller;

import com.company.pritomatic.rmc.dto.QuotationDTO;
import com.company.pritomatic.rmc.service.QuotationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/quotation")
@RequiredArgsConstructor
public class QuotationController {

    private final QuotationService quotationService;

    @PostMapping("/calculate")
    public QuotationDTO calculate(@RequestBody QuotationDTO quotationDTO) {
        return quotationService.calculate(quotationDTO);
    }
}
