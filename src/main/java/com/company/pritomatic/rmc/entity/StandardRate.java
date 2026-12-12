package com.company.pritomatic.rmc.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "standard_rate")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StandardRate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "plant", nullable = false)
    private String plant;

    @Column(name = "cement_in_kg")
    private Double cementInKg;

    @Column(name = "flyash")
    private Double flyash;

    @Column(name = "ten_mm")
    private Double tenMm;

    @Column(name = "twenty_mm")
    private Double twentyMm;

    @Column(name = "crush_sand")
    private Double crushSand;

    @Column(name = "admixture_in_kg")
    private Double admixtureInKg;

    @Column(name = "admixture_mid_pc")
    private Double admixtureMidPc;

    @Column(name = "water_in_kg")
    private Double waterInKg;

    @Column(name = "diesel_rate")
    private Double dieselRate;

    @Column(name = "cement_in_mt")
    private Double cementInMt;

    @Column(name = "flyash_in_mt")
    private Double flyashInMt;

    @Column(name = "admx_high_pc")
    private Double admxHighPc;

    @Column(name = "updated_date")
    private LocalDateTime updatedDate;

    @Column(name = "production_cost")
    private Double productionCost;

    @Column(name = "profit_cost")
    private Double profitCost;

    @Column(name = "transportation_cost")
    private Double transportationCost;

    @Column(name = "pumping_cost")
    private Double pumpingCost;
}
