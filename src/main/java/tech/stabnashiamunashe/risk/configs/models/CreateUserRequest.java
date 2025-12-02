package tech.stabnashiamunashe.risk.configs.models;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import tech.stabnashiamunashe.risk.user_management.enums.UserRole;

import java.util.Set;

public record CreateUserRequest(
        String username,
        @NotBlank @Size(max = 100) String firstName,
        @NotBlank @Size(max = 100) String lastName,
        @NotBlank @Size(max = 100) String password,
        @NotBlank @Email @Size(max = 150) String email,
        @Size(max = 20) String phoneNumber,
        @Size(max = 100) String jobTitle,
        @NotNull Long smiId,
        @NotNull Set<UserRole> roles
) {}
