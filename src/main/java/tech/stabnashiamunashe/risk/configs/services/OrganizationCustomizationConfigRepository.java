package tech.stabnashiamunashe.risk.configs.services;

import org.springframework.data.jpa.repository.JpaRepository;
import tech.stabnashiamunashe.risk.configs.models.OrganizationCustomizationConfig;

public interface OrganizationCustomizationConfigRepository extends JpaRepository<OrganizationCustomizationConfig, Long> {
}