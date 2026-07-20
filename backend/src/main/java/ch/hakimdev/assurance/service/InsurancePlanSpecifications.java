package ch.hakimdev.assurance.service;

import ch.hakimdev.assurance.model.Canton;
import ch.hakimdev.assurance.model.InsurancePlan;
import ch.hakimdev.assurance.model.PlanType;
import org.springframework.data.jpa.domain.Specification;

import java.math.BigDecimal;

/**
 * Reusable JPA Specifications used to build the dynamic filter query
 * for GET /api/plans.
 */
public final class InsurancePlanSpecifications {

    private InsurancePlanSpecifications() {
    }

    public static Specification<InsurancePlan> hasCanton(Canton canton) {
        return (root, query, cb) -> canton == null ? null : cb.equal(root.get("canton"), canton);
    }

    public static Specification<InsurancePlan> hasType(PlanType type) {
        return (root, query, cb) -> type == null ? null : cb.equal(root.get("type"), type);
    }

    public static Specification<InsurancePlan> deductibleGte(BigDecimal min) {
        return (root, query, cb) -> min == null ? null : cb.greaterThanOrEqualTo(root.get("deductible"), min);
    }

    public static Specification<InsurancePlan> deductibleLte(BigDecimal max) {
        return (root, query, cb) -> max == null ? null : cb.lessThanOrEqualTo(root.get("deductible"), max);
    }
}
