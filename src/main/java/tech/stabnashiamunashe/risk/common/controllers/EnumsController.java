package tech.stabnashiamunashe.risk.common.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tech.stabnashiamunashe.risk.user_management.enums.UserRole;
import tech.stabnashiamunashe.risk.utils.constants.enums.*;

@RestController
@RequestMapping("/api/v1/enums")
public class EnumsController {

    @GetMapping("/user-roles")
    public UserRole[] getUserRoles() {
        return UserRole.values();
    }
    @GetMapping("/risk-levels")
    public RiskLevel[] getRiskLevels() {
        return RiskLevel.values();
    }

    @GetMapping("/action-statuses")
    public ActionStatus[] getActionStatues() {
        return ActionStatus.values();
    }

    @GetMapping("/risk-statuses")
    public RiskStatus[] getRiskStatuses() {
        return RiskStatus.values();
    }

    @GetMapping("/action-types")
    public ActionType[] getActionTypes() {
        return ActionType.values();
    }

    @GetMapping("/risk-types")
    public RiskType[] getRiskTypes() {
        return RiskType.values();
    }

    @GetMapping("/assessment-types")
    public AssessmentType[] getAssessmentTypes() {
        return AssessmentType.values();
    }

    @GetMapping("/control-types")
    public ControlType[] getControlTypes() {
        return ControlType.values();
    }

    @GetMapping("/control-nature")
    public ControlNature[] getControlNatures() {
        return ControlNature.values();
    }

    @GetMapping("/control-statuses")
    public ControlStatus[] getControlStatuses() {
        return ControlStatus.values();
    }

    @GetMapping("/incident-severities")
    public IncidentSeverity[] getIncidentSeverities() {
        return IncidentSeverity.values();
    }

    @GetMapping("/incident-statuses")
    public IncidentStatus[] getIncidentStatuses() {
        return IncidentStatus.values();
    }


    @GetMapping("/priority-levels")
    public Priority[] getPriority() {
        return Priority.values();
    }

    @GetMapping("/testing-results")
    public TestingResult[] getTestingResults() {
        return TestingResult.values();
    }

    @GetMapping("/testing-statuses")
    public TestingResult[] getTestingStatuses() {
        return TestingResult.values();
    }

    @GetMapping("/testing-types")
    public TestingType[] getTestingTypes() {
        return TestingType.values();
    }

    @GetMapping("/treatment-statuses")
    public TreatmentStatus[] getTreatmentStatuses() {
        return TreatmentStatus.values();
    }

    @GetMapping("/treatment-strategies")
    public TreatmentStatus[] getTreatmentTypes() {
        return TreatmentStatus.values();
    }

    @GetMapping("/primary-risks")
    public PrimaryRisk[] getPrimaryRisks() {
        return PrimaryRisk.values();
    }

    @GetMapping("/secondary-risks")
    public SecondaryRisk[] getSecondaryRisks() {
        return SecondaryRisk.values();
    }

    @GetMapping("/tertiary-risks")
    public TertiaryRisk[] getTertiaryRisks() {
        return TertiaryRisk.values();
    }

    @GetMapping("/approval-statuses")
    public ApprovalStatus[] getApprovalStatuses() {
        return ApprovalStatus.values();
    }

    @GetMapping("/escalation-levels")
    public EscalationLevel[] getEscalationLevels() {
        return EscalationLevel.values();
    }

    @GetMapping("/date-types")
    public DateType[] getDateTypes() {
        return DateType.values();
    }


    @GetMapping("/transfer-types")
    public TransferType[] getTransferTypes() {
        return TransferType.values();
    }

}
