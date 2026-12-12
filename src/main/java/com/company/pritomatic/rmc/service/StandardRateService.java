
package com.company.pritomatic.rmc.service;

import com.company.pritomatic.rmc.entity.StandardRate;
import com.company.pritomatic.rmc.repository.StandardRateRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
public class StandardRateService {

    private final StandardRateRepository standardRateRepository;

    public List<StandardRate> getAllStandardRates() {
        return standardRateRepository.findAll();
    }

    // Calculate derived values
    private void calculateRates(StandardRate standardRate) {

        // Cement MT calculation with 18% GST
        if (standardRate.getCementInKg() != null) {
            double cementBaseCost =
                    standardRate.getCementInKg() * 1000;

            double gst = cementBaseCost * 0.18;

            standardRate.setCementInMt(cementBaseCost + gst);
        }

        // Flyash MT calculation
        if (standardRate.getFlyash() != null) {
            standardRate.setFlyashInMt(
                    standardRate.getFlyash() * 1000
            );
        }
    }

    public StandardRate addStandardRate(StandardRate standardRate) {

        standardRate.setId(null);

        calculateRates(standardRate);

        standardRate.setUpdatedDate(LocalDateTime.now());

        return standardRateRepository.save(standardRate);
    }

    public StandardRate updateStandardRate(
            Long id, StandardRate standardRate) {

        StandardRate existing = standardRateRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException(
                        "Standard rate not found with id: " + id
                ));

        existing.setPlant(standardRate.getPlant());
        existing.setCementInKg(standardRate.getCementInKg());
        existing.setFlyash(standardRate.getFlyash());
        existing.setTenMm(standardRate.getTenMm());
        existing.setTwentyMm(standardRate.getTwentyMm());
        existing.setCrushSand(standardRate.getCrushSand());
        existing.setAdmixtureInKg(standardRate.getAdmixtureInKg());
        existing.setAdmixtureMidPc(standardRate.getAdmixtureMidPc());
        existing.setWaterInKg(standardRate.getWaterInKg());
        existing.setDieselRate(standardRate.getDieselRate());
        existing.setAdmxHighPc(standardRate.getAdmxHighPc());
        existing.setProductionCost(standardRate.getProductionCost());
        existing.setProfitCost(standardRate.getProfitCost());
        existing.setTransportationCost(standardRate.getTransportationCost());
        existing.setPumpingCost(standardRate.getPumpingCost());

        calculateRates(existing);

        existing.setUpdatedDate(LocalDateTime.now());

        return standardRateRepository.save(existing);
    }
}
