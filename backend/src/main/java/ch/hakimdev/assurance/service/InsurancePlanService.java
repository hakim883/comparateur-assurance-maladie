package ch.hakimdev.assurance.service;

import ch.hakimdev.assurance.dto.InsurancePlanDto;
import ch.hakimdev.assurance.exception.ResourceNotFoundException;
import ch.hakimdev.assurance.model.Canton;
import ch.hakimdev.assurance.model.InsurancePlan;
import ch.hakimdev.assurance.model.PlanType;
import ch.hakimdev.assurance.repository.InsurancePlanRepository;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class InsurancePlanService {

    private static final int MAX_COMPARE = 3;
    private static final int MIN_COMPARE = 2;

    private final InsurancePlanRepository repository;

    public InsurancePlanService(InsurancePlanRepository repository) {
        this.repository = repository;
    }

    /**
     * Filters plans by canton, plan type and an optional deductible (franchise) range.
     * Any parameter left null is ignored, so calling this with all nulls returns every plan.
     */
    public List<InsurancePlanDto> findPlans(Canton canton, PlanType type,
                                             BigDecimal minDeductible, BigDecimal maxDeductible) {
        if (minDeductible != null && maxDeductible != null && minDeductible.compareTo(maxDeductible) > 0) {
            throw new IllegalArgumentException("minDeductible must not be greater than maxDeductible");
        }

        Specification<InsurancePlan> spec = Specification
                .where(InsurancePlanSpecifications.hasCanton(canton))
                .and(InsurancePlanSpecifications.hasType(type))
                .and(InsurancePlanSpecifications.deductibleGte(minDeductible))
                .and(InsurancePlanSpecifications.deductibleLte(maxDeductible));

        return repository.findAll(spec).stream()
                .map(InsurancePlanDto::fromEntity)
                .toList();
    }

    public InsurancePlanDto getPlan(Long id) {
        return repository.findById(id)
                .map(InsurancePlanDto::fromEntity)
                .orElseThrow(() -> new ResourceNotFoundException("Insurance plan not found: id=" + id));
    }

    /**
     * Returns the requested plans, in the given order, for side-by-side comparison.
     * Between 2 and 3 distinct plan ids must be supplied.
     */
    public List<InsurancePlanDto> comparePlans(List<Long> ids) {
        if (ids == null) {
            throw new IllegalArgumentException("ids must not be null");
        }
        List<Long> distinctIds = ids.stream().distinct().toList();
        if (distinctIds.size() < MIN_COMPARE || distinctIds.size() > MAX_COMPARE) {
            throw new IllegalArgumentException(
                    "You must select between " + MIN_COMPARE + " and " + MAX_COMPARE + " distinct plans to compare");
        }

        List<InsurancePlanDto> found = distinctIds.stream()
                .map(this::getPlan)
                .toList();

        return found;
    }
}
