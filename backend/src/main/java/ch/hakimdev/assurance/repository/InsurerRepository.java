package ch.hakimdev.assurance.repository;

import ch.hakimdev.assurance.model.Insurer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InsurerRepository extends JpaRepository<Insurer, Long> {
}
