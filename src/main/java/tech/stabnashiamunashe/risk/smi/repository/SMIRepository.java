package tech.stabnashiamunashe.risk.smi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tech.stabnashiamunashe.risk.smi.model.SMI;

import java.util.Optional;

@Repository
public interface SMIRepository extends JpaRepository<SMI, Long> {

    Optional<SMI> findByRegistrationNumber(String registrationNumber);

    Optional<SMI> findByUser_Id(Long userId);

}