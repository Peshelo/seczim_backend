package tech.stabnashiamunashe.risk.configs.models;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Builder;
import tech.stabnashiamunashe.risk.user_management.enums.UserRole;

import java.time.LocalDateTime;
import java.util.Set;

@Builder
public record UserDto(
        Long id,
        @NotBlank @Size(max = 100) String username,
        @NotBlank @Size(max = 100) String firstName,
        @NotBlank @Size(max = 100) String lastName,
        @NotBlank @Email @Size(max = 150) String email,
        @Size(max = 20) String phoneNumber,
        @Size(max = 100) String jobTitle,
        @Size(max = 100) String department,
        Long businessUnitId,
        String businessUnitName,
        Long managerId,
        String managerFullName,
        @NotNull Boolean active,
        @NotNull Set<UserRole> roles,
        @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
        LocalDateTime lastLogin,
        @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
        LocalDateTime createdAt,
        @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
        LocalDateTime updatedAt
) {
    public String getFullName() {
        return firstName + " " + lastName;
    }
}
