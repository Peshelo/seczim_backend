package tech.stabnashiamunashe.risk.configs.models;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;
import tech.stabnashiamunashe.risk.common.BaseEntity;
import tech.stabnashiamunashe.risk.smi.model.SMI;
import tech.stabnashiamunashe.risk.user_management.enums.UserRole;
import tech.stabnashiamunashe.risk.notifications.model.Notifications;
import tech.stabnashiamunashe.risk.utils.constants.enums.FinancialEntityType;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@RequiredArgsConstructor
@AllArgsConstructor
@SuperBuilder
@Entity
@Table(name = "users")
public class User extends BaseEntity {

    @Column(nullable = false, unique = true, length = 100)
    private String username;

    @Column(nullable = false, length = 100)
    private String firstName;

    @Column(nullable = false, length = 100)
    private String lastName;

    @Column(nullable = false, unique = true, length = 150)
    private String email;

    @Column(nullable = false)
    private String password;

    @Column(length = 20)
    private String phoneNumber;

    @Column(length = 100)
    private String jobTitle;

    @Column(length = 100)
    private String department;

    @Enumerated(EnumType.STRING)
    private FinancialEntityType financialEntityType;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "assigned_smi_id")
    @JsonBackReference
    private SMI assignedSmi;


    @Column(nullable = false)
    private Boolean active = true;

    @ElementCollection(targetClass = UserRole.class, fetch = FetchType.EAGER)
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Set<UserRole> roles = new HashSet<>();

    @Column(name = "last_login")
    private LocalDateTime lastLogin;

    @ManyToMany(mappedBy = "users", fetch = FetchType.LAZY)
    private Set<Notifications> notifications = new HashSet<>();

    public String getFullName() {
        return firstName + " " + lastName;
    }
}
