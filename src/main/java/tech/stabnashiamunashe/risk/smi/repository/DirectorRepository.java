package tech.stabnashiamunashe.risk.smi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tech.stabnashiamunashe.risk.smi.model.Director;

import java.util.List;

@Repository
public interface DirectorRepository extends JpaRepository<Director, Long> {
    List<Director> findBySmiId(Long smiId);
}