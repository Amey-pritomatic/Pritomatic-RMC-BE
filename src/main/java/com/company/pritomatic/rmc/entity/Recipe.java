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

@Entity
@Table(name = "recipe")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Recipe {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "grade", nullable = false)
    private String grade;

    @Column(name = "cement")
    private Double cement;

    @Column(name = "flyash")
    private Double flyash;

    @Column(name = "crush_sand")
    private Double crushSand;

    @Column(name = "twenty_mm")
    private Double twentyMm;

    @Column(name = "ten_mm")
    private Double tenMm;

    @Column(name = "water")
    private Double water;

    @Column(name = "admixture")
    private Double admixture;

    @Column(name = "mid_pc_admx")
    private Double midPcAdmx;

    @Column(name = "admx_high_pc")
    private Double admxHighPc;

    @Column(name = "basic_rate")
    private Double basicRate;

    @Column(name = "gross_rate")
    private Double grossRate;
}
