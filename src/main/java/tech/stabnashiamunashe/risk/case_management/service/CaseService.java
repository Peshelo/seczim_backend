package tech.stabnashiamunashe.risk.case_management.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.stabnashiamunashe.risk.case_management.model.Case;
import tech.stabnashiamunashe.risk.case_management.repository.CaseRepository;
import tech.stabnashiamunashe.risk.smi.model.SMI;
import tech.stabnashiamunashe.risk.smi.repository.SMIRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CaseService {

    private final CaseRepository caseRepository;
    private final SMIRepository smiRepository;

    @Transactional
    public Case createCase(Case caseEntity, List<Long> smiIds) {
        // Fetch SMIs and link them
        List<SMI> smis = smiRepository.findAllById(smiIds);
        caseEntity.setInvolvedSMIs(smis);

        // Save case
        Case savedCase = caseRepository.save(caseEntity);

        // Add the case to each SMI's list
        for (SMI smi : smis) {
            smi.getCases().add(savedCase);
        }

        return savedCase;
    }

    public List<Case> getCasesBySmiId(Long smiId) {
        return caseRepository.findByInvolvedSMIs_Id(smiId);
    }

    public List<Case> getAllCases() {
        return caseRepository.findAll();
    }

    public Case getCaseById(Long id) {
        return caseRepository.findById(id).orElseThrow(() -> new RuntimeException("Case not found"));
    }

}
