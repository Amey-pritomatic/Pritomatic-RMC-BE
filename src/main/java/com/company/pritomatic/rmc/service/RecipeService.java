
package com.company.pritomatic.rmc.service;

import com.company.pritomatic.rmc.entity.Recipe;
import com.company.pritomatic.rmc.entity.StandardRate;
import com.company.pritomatic.rmc.repository.RecipeRepository;
import com.company.pritomatic.rmc.repository.StandardRateRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
public class RecipeService {

    private static final double GST_MULTIPLIER = 1.18;

    private final RecipeRepository recipeRepository;
    private final StandardRateRepository standardRateRepository;

    public List<Recipe> getAllRecipes() {
        return recipeRepository.findAll();
    }

    // Add Recipe - Calculate rates before saving
    public Recipe addRecipe(Recipe recipe) {

        recipe.setId(null);

        calculateRecipeRates(recipe);

        return recipeRepository.save(recipe);
    }

    // Update Recipe - Recalculate rates before saving
    public Recipe updateRecipe(Long id, Recipe recipe) {

        Recipe existing = recipeRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException(
                        "Recipe not found with id: " + id));

        existing.setGrade(recipe.getGrade());
        existing.setCement(recipe.getCement());
        existing.setFlyash(recipe.getFlyash());
        existing.setCrushSand(recipe.getCrushSand());
        existing.setTwentyMm(recipe.getTwentyMm());
        existing.setTenMm(recipe.getTenMm());
        existing.setWater(recipe.getWater());
        existing.setAdmixture(recipe.getAdmixture());
        existing.setMidPcAdmx(recipe.getMidPcAdmx());
        existing.setAdmxHighPc(recipe.getAdmxHighPc());

        calculateRecipeRates(existing);

        return recipeRepository.save(existing);
    }

    // Calculate Basic Rate and Gross Rate
    private void calculateRecipeRates(Recipe recipe) {

        StandardRate rate = standardRateRepository
                .findTopByOrderByUpdatedDateDesc();

        if (rate == null) {
            throw new NoSuchElementException(
                    "No standard rate found to calculate recipe cost");
        }

        double mcost =
                nz(recipe.getCement()) * nz(rate.getCementInKg())
                        + nz(recipe.getFlyash()) * nz(rate.getFlyash())
                        + nz(recipe.getCrushSand()) * nz(rate.getCrushSand())
                        + nz(recipe.getTwentyMm()) * nz(rate.getTwentyMm())
                        + nz(recipe.getTenMm()) * nz(rate.getTenMm())
                        + nz(recipe.getWater()) * nz(rate.getWaterInKg())
                        + nz(recipe.getAdmixture()) * nz(rate.getAdmixtureInKg())
                        + nz(recipe.getMidPcAdmx()) * nz(rate.getAdmixtureMidPc())
                        + nz(recipe.getAdmxHighPc()) * nz(rate.getAdmxHighPc());

        double basicRate =
                mcost
                        + nz(rate.getProductionCost())
                        + nz(rate.getProfitCost())
                        + nz(rate.getTransportationCost())
                        + nz(rate.getPumpingCost());

        double grossRate = basicRate * GST_MULTIPLIER;

        recipe.setBasicRate(basicRate);
        recipe.setGrossRate(grossRate);
    }

    private double nz(Double value) {
        return value == null ? 0.0 : value;
    }
}
