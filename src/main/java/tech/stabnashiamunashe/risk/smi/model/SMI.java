package tech.stabnashiamunashe.risk.smi.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;
import tech.stabnashiamunashe.risk.case_management.model.Case;
import tech.stabnashiamunashe.risk.configs.models.User;
import tech.stabnashiamunashe.risk.utils.constants.enums.FinancialEntityType;
import tech.stabnashiamunashe.risk.utils.constants.enums.RiskRating;
import tech.stabnashiamunashe.risk.utils.constants.enums.SMIStatus;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "smi")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SMI {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String companyName;
    private String registrationNumber;

    @Enumerated(EnumType.STRING)
    private FinancialEntityType financialEntityType;

    private String country;
    private String city;
    private String address;
    private LocalDate dateOfIncorporation;
    private String taxIdentificationNumber;
    private String website;
    private String contactPerson;
    private String contactEmail;
    private String contactPhone;

    @Enumerated(EnumType.STRING)
    private RiskRating riskRating;
    private Double riskScore;

    @Enumerated(EnumType.STRING)
    private SMIStatus status;

    private String notes;

    @OneToMany(mappedBy = "smi", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Director> directors = new HashSet<>();

    @OneToOne(mappedBy = "assignedSmi", fetch = FetchType.LAZY)
    @JsonManagedReference
    private User user;



    @ManyToMany(mappedBy = "involvedSMIs")
    private List<Case> cases;

}
