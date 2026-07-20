package ch.hakimdev.assurance.service;

import ch.hakimdev.assurance.dto.InsurancePlanDto;
import ch.hakimdev.assurance.exception.ResourceNotFoundException;
import ch.hakimdev.assurance.model.Canton;
import ch.hakimdev.assurance.model.InsurancePlan;
import ch.hakimdev.assurance.model.Insurer;
import ch.hakimdev.assurance.model.PlanType;
import ch.hakimdev.assurance.repository.InsurancePlanRepository;
import ch.hakimdev.assurance.repository.InsurerRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@SpringBootTest
class InsurancePlanServiceTest {

    @Autowired
    private InsurancePlanService service;

    @Autowired
    private InsurancePlanRepository planRepository;

    @Autowired
    private InsurerRepository insurerRepository;

    private Long geBasicLowDeductibleId;
    private Long geBasicHighDeductibleId;
    private Long vdSupplementaryId;

    @BeforeEach
    void setUp() {
        planRepository.deleteAll();
        insurerRepository.deleteAll();

        Insurer insurer = insurerRepository.save(new Insurer("Test Insurer"));

        geBasicLowDeductibleId = planRepository.save(new InsurancePlan(
                insurer, PlanType.BASIC, "GE Basic Low", Canton.GE,
                BigDecimal.valueOf(400), BigDecimal.valueOf(300), "desc")).getId();

        geBasicHighDeductibleId = planRepository.save(new InsurancePlan(
                insurer, PlanType.BASIC, "GE Basic High", Canton.GE,
                BigDecimal.valueOf(300), BigDecimal.valueOf(2500), "desc")).getId();

        vdSupplementaryId = planRepository.save(new InsurancePlan(
                insurer, PlanType.SUPPLEMENTARY, "VD Supplementary", Canton.VD,
                BigDecimal.valueOf(50), BigDecimal.ZERO, "desc")).getId();
    }

    @Test
    void findPlans_withNoFilters_returnsAllPlans() {
        List<InsurancePlanDto> result = service.findPlans(null, null, null, null);
        assertThat(result).hasSize(3);
    }

    @Test
    void findPlans_filtersByCanton() {
        List<InsurancePlanDto> result = service.findPlans(Canton.GE, null, null, null);
        assertThat(result).hasSize(2);
        assertThat(result).allMatch(p -> p.canton() == Canton.GE);
    }

    @Test
    void findPlans_filtersByType() {
        List<InsurancePlanDto> result = service.findPlans(null, PlanType.SUPPLEMENTARY, null, null);
        assertThat(result).hasSize(1);
        assertThat(result.get(0).id()).isEqualTo(vdSupplementaryId);
    }

    @Test
    void findPlans_filtersByDeductibleRange() {
        List<InsurancePlanDto> result = service.findPlans(
                Canton.GE, null, BigDecimal.valueOf(1000), BigDecimal.valueOf(3000));
        assertThat(result).hasSize(1);
        assertThat(result.get(0).id()).isEqualTo(geBasicHighDeductibleId);
    }

    @Test
    void findPlans_combinesAllFilters() {
        List<InsurancePlanDto> result = service.findPlans(
                Canton.GE, PlanType.BASIC, BigDecimal.valueOf(0), BigDecimal.valueOf(500));
        assertThat(result).hasSize(1);
        assertThat(result.get(0).id()).isEqualTo(geBasicLowDeductibleId);
    }

    @Test
    void findPlans_invalidRange_throws() {
        assertThatThrownBy(() -> service.findPlans(
                null, null, BigDecimal.valueOf(2000), BigDecimal.valueOf(100)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void getPlan_returnsPlan() {
        InsurancePlanDto dto = service.getPlan(geBasicLowDeductibleId);
        assertThat(dto.name()).isEqualTo("GE Basic Low");
    }

    @Test
    void getPlan_unknownId_throwsNotFound() {
        assertThatThrownBy(() -> service.getPlan(999_999L))
                .isInstanceOf(ResourceNotFoundException.class);
    }

    @Test
    void comparePlans_returnsRequestedPlans() {
        List<InsurancePlanDto> result = service.comparePlans(
                List.of(geBasicLowDeductibleId, geBasicHighDeductibleId));
        assertThat(result).hasSize(2);
    }

    @Test
    void comparePlans_tooFew_throws() {
        assertThatThrownBy(() -> service.comparePlans(List.of(geBasicLowDeductibleId)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void comparePlans_tooMany_throws() {
        assertThatThrownBy(() -> service.comparePlans(List.of(1L, 2L, 3L, 4L)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void comparePlans_duplicateIdsCollapsedThenValidated() {
        // Same id repeated 3 times collapses to 1 distinct id -> below the minimum of 2 -> should throw
        assertThatThrownBy(() -> service.comparePlans(
                List.of(geBasicLowDeductibleId, geBasicLowDeductibleId, geBasicLowDeductibleId)))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
