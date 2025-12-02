package tech.stabnashiamunashe.risk.case_management.controller;


import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tech.stabnashiamunashe.risk.case_management.model.Case;
import tech.stabnashiamunashe.risk.case_management.model.CaseRequest;
import tech.stabnashiamunashe.risk.case_management.service.CaseService;

import java.util.List;

@RestController
@RequestMapping("/api/cases")
@RequiredArgsConstructor
public class CaseController {

    private final CaseService caseService;

    // Create case and link SMIs
    @PostMapping
    public ResponseEntity<Case> createCase(@RequestBody CaseRequest request) {
        Case caseEntity = Case.builder()
                .caseType(request.getCaseType())
                .priority(request.getPriority())
                .title(request.getTitle())
                .description(request.getDescription())
                .initialRiskLevel(request.getInitialRiskLevel())
                .estimatedValue(request.getEstimatedValue())
                .sourceType(request.getSourceType())
                .dateReported(request.getDateReported())
                .dateOfIncident(request.getDateOfIncident())
                .jurisdiction(request.getJurisdiction())
                .sourceDetails(request.getSourceDetails())
                .investigationMethod(request.getInvestigationMethod())
                .caseStatus(request.getCaseStatus())
                .investigationStartDate(request.getInvestigationStartDate())
                .investigationEndDate(request.getInvestigationEndDate())
                .involvedPersons(request.getInvolvedPersons())
                .otherParties(request.getOtherParties())
                .attachments(request.getAttachments())
                .internalNotes(request.getInternalNotes())
                .confirmation(request.getConfirmation())
                .build();

        Case created = caseService.createCase(caseEntity, request.getSmiIds());
        return ResponseEntity.ok(created);
    }

    // Fetch all cases
    @GetMapping
    public ResponseEntity<List<Case>> getAllCases() {
        return ResponseEntity.ok(caseService.getAllCases());
    }

    // Fetch cases by SMI ID
    @GetMapping("/smi/{smiId}")
    public ResponseEntity<List<Case>> getCasesBySmi(@PathVariable Long smiId) {
        return ResponseEntity.ok(caseService.getCasesBySmiId(smiId));
    }

    // Fetch single case
    @GetMapping("/{id}")
    public ResponseEntity<Case> getCaseById(@PathVariable Long id) {
        return ResponseEntity.ok(caseService.getCaseById(id));
    }


}
