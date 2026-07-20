package ch.hakimdev.assurance.controller;

import ch.hakimdev.assurance.dto.InsurancePlanDto;
import ch.hakimdev.assurance.model.Canton;
import ch.hakimdev.assurance.model.PlanType;
import ch.hakimdev.assurance.service.InsurancePlanService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/plans")
public class InsurancePlanController {

    private final InsurancePlanService service;

    public InsurancePlanController(InsurancePlanService service) {
        this.service = service;
    }

    /**
     * GET /api/plans?canton=GE&type=BASIC&minDeductible=300&maxDeductible=1500
     * All query params are optional.
     */
    @GetMapping
    public List<InsurancePlanDto> listPlans(
            @RequestParam(required = false) Canton canton,
            @RequestParam(required = false) PlanType type,
            @RequestParam(required = false) BigDecimal minDeductible,
            @RequestParam(required = false) BigDecimal maxDeductible
    ) {
        return service.findPlans(canton, type, minDeductible, maxDeductible);
    }

    @GetMapping("/{id}")
    public InsurancePlanDto getPlan(@PathVariable Long id) {
        return service.getPlan(id);
    }

    /**
     * GET /api/plans/compare?ids=1,2,3
     */
    @GetMapping("/compare")
    public List<InsurancePlanDto> comparePlans(@RequestParam List<Long> ids) {
        return service.comparePlans(ids);
    }
}
