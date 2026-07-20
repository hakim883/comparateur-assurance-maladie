package ch.hakimdev.assurance.dto;

import ch.hakimdev.assurance.model.Canton;
import ch.hakimdev.assurance.model.InsurancePlan;
import ch.hakimdev.assurance.model.PlanType;

import java.math.BigDecimal;

/**
 * Flat, read-only representation of an InsurancePlan returned by the API.
 */
public record InsurancePlanDto(
        Long id,
        String insurerName,
        PlanType type,
        String name,
        Canton canton,
        BigDecimal monthlyPremium,
        BigDecimal deductible,
        String coverageDescription
) {
    public static InsurancePlanDto fromEntity(InsurancePlan plan) {
        return new InsurancePlanDto(
                plan.getId(),
                plan.getInsurer().getName(),
                plan.getType(),
                plan.getName(),
                plan.getCanton(),
                plan.getMonthlyPremium(),
                plan.getDeductible(),
                plan.getCoverageDescription()
        );
    }
}
