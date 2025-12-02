package tech.stabnashiamunashe.risk.configs.models;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import tech.stabnashiamunashe.risk.user_management.enums.UserRole;

import java.util.Set;

public record UpdateUserRequest(
        @NotBlank @Size(max = 100) String firstName,
        @NotBlank @Size(max = 100) String lastName,
        @NotBlank @Email @Size(max = 150) String email,
        @Size(max = 20) String phoneNumber,
        @Size(max = 100) String jobTitle,
        @Size(max = 100) String department,
        Long businessUnitId,
        Long managerId,
        @NotNull Boolean active,
        @NotNull Set<UserRole> roles
) {}