package tech.stabnashiamunashe.risk.user_management.dto;

import lombok.Builder;
import tech.stabnashiamunashe.risk.user_management.enums.UserRole;

import java.util.Set;

@Builder
public record UserSummaryDto(
        Long id,
        String username,
        String fullName,
        String email,
        String jobTitle,
        String department,
        String businessUnitName,
        Set<UserRole> roles,
        Boolean active
) {}