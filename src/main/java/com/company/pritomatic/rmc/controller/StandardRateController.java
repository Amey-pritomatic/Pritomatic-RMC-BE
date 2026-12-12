package com.company.pritomatic.rmc.controller;

import com.company.pritomatic.rmc.entity.StandardRate;
import com.company.pritomatic.rmc.service.StandardRateService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/standard-rate")
@RequiredArgsConstructor
public class StandardRateController {

    private final StandardRateService standardRateService;

    @GetMapping
    public List<StandardRate> getAllStandardRates() {
        return standardRateService.getAllStandardRates();
    }

    @PostMapping
    public StandardRate addStandardRate(@RequestBody StandardRate standardRate) {
        return standardRateService.addStandardRate(standardRate);
    }

    @PutMapping("/{id}")
    public StandardRate updateStandardRate(@PathVariable Long id, @RequestBody StandardRate standardRate) {
        return standardRateService.updateStandardRate(id, standardRate);
    }
}
