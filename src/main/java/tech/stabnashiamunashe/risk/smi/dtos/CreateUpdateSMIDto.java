package tech.stabnashiamunashe.risk.smi.dtos;

import lombok.Data;
import tech.stabnashiamunashe.risk.utils.constants.enums.FinancialEntityType;
import tech.stabnashiamunashe.risk.utils.constants.enums.RiskRating;
import tech.stabnashiamunashe.risk.utils.constants.enums.SMIStatus;

import java.time.LocalDate;

@Data
public class CreateUpdateSMIDto {
    private String companyName;
    private String registrationNumber;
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
    private RiskRating riskRating;
    private Double riskScore;
    private SMIStatus status;
    private String notes;
}