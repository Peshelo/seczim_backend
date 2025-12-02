package tech.stabnashiamunashe.risk.smi.dtos;

import lombok.Data;
import tech.stabnashiamunashe.risk.utils.constants.enums.Nationality;

import java.time.LocalDate;

@Data
public class DirectorDto {
    private Long id;
    private String fullName;
    private String idNumber;
    private String passportNumber;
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
    private Long smiId;
}