package ch.hakimdev.assurance.repository;

import ch.hakimdev.assurance.model.InsurancePlan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface InsurancePlanRepository extends JpaRepository<InsurancePlan, Long>,
        JpaSpecificationExecutor<InsurancePlan> {
}
