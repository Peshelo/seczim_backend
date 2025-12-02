package tech.stabnashiamunashe.risk.case_management.model;

import jakarta.persistence.*;
import lombok.*;
import tech.stabnashiamunashe.risk.smi.model.SMI;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "cases")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Case {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Basic Info
    private String caseType;          // e.g., "SUSPICIOUS_ACTIVITY"
    private String priority;          // e.g., "HIGH"
    private String title;
    @Column(length = 2000)
    private String description;
    private String initialRiskLevel;  // e.g., "MODERATE"
    private BigDecimal estimatedValue;

    // Case Details
    private String sourceType;        // e.g., "SMI_REPORT"
    private LocalDate dateReported;
    private LocalDate dateOfIncident;
    private String jurisdiction;      // e.g., "DOMESTIC"
    @Column(length = 500)
    private String sourceDetails;
    private String investigationMethod; // e.g., "FIELD_INVESTIGATION"
    private String caseStatus;        // e.g., "DRAFT"
    private LocalDate investigationStartDate;
    private LocalDate investigationEndDate;

    @ManyToMany
    @JoinTable(
            name = "case_smis",
            joinColumns = @JoinColumn(name = "case_id"),
            inverseJoinColumns = @JoinColumn(name = "smi_id")
    )
    private List<SMI> involvedSMIs;

    @ElementCollection
    @CollectionTable(name = "case_persons", joinColumns = @JoinColumn(name = "case_id"))
    @Column(name = "person_name")
    private List<String> involvedPersons; // just store names for simplicity

    @Column(length = 500)
    private String otherParties;

    // Attachments
    @ElementCollection
    @CollectionTable(name = "case_attachments", joinColumns = @JoinColumn(name = "case_id"))
    @Column(name = "file_name")
    private List<String> attachments; // store filenames

    // Internal notes
    @Column(length = 1000)
    private String internalNotes;

    // Confirmation
    private Boolean confirmation;  // true if confirmed

}
