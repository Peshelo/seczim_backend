package tech.stabnashiamunashe.risk.case_management.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tech.stabnashiamunashe.risk.case_management.model.Case;

import java.util.List;

@Repository
public interface CaseRepository extends JpaRepository<Case, Long> {

    // Fetch all cases for a given SMI
    List<Case> findByInvolvedSMIs_Id(Long smiId);

}
