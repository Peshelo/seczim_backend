package tech.stabnashiamunashe.risk.smi.dtos;

import lombok.Data;
import tech.stabnashiamunashe.risk.utils.constants.enums.FinancialEntityType;
import tech.stabnashiamunashe.risk.user_management.enums.UserRole;

import java.time.LocalDateTime;
import java.util.Set;

@Data
public class SMIUserDto {
    private Long id;
    private String username;
    private String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;
    private String jobTitle;
    private String department;
    private FinancialEntityType financialEntityType;
    private Long assignedSmiId;
    private String assignedSmiName; // For display purposes
    private Boolean active;
    private Set<UserRole> roles;
    private LocalDateTime lastLogin;
    private String fullName;
}
