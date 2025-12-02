package tech.stabnashiamunashe.risk.smi.model;

import jakarta.persistence.*;
import lombok.*;
import tech.stabnashiamunashe.risk.utils.constants.enums.Nationality;

import java.time.LocalDate;

@Entity
@Table(name = "directors")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Director {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fullName;
    private String idNumber;
    private String passportNumber;

    @Enumerated(EnumType.STRING)
    private Nationality nationality;

    private String position;
    private Double shareholdingPercentage;
    private LocalDate appointmentDate;
    private LocalDate dateOfBirth;
    private String residentialAddress;
    private String email;
    private String phoneNumber;
    private Boolean isPEP;
    private String pepDetails;
    private Boolean hasCriminalRecord;
    private String criminalRecordDetails;
    private String professionalQualifications;
    private Integer yearsOfExperience;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "smi_id")
    @ToString.Exclude
    private SMI smi;
}