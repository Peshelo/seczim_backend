package tech.stabnashiamunashe.risk.case_management.model;

import lombok.Data;

import java.util.List;

@Data
public class CaseRequest {
    private String caseType;
    private String priority;
    private String title;
    private String description;
    private String initialRiskLevel;
    private java.math.BigDecimal estimatedValue;

    private String sourceType;
    private java.time.LocalDate dateReported;
    private java.time.LocalDate dateOfIncident;
    private String jurisdiction;
    private String sourceDetails;
    private String investigationMethod;
    private String caseStatus;
    private java.time.LocalDate investigationStartDate;
    private java.time.LocalDate investigationEndDate;

    private List<Long> smiIds;           // SMI IDs to link
    private List<String> involvedPersons;
    private String otherParties;
    private List<String> attachments;
    private String internalNotes;
    private Boolean confirmation;
}
