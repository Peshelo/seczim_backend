package tech.stabnashiamunashe.risk.smi.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.User;
import org.springframework.web.bind.annotation.*;
import tech.stabnashiamunashe.risk.smi.dtos.*;
import tech.stabnashiamunashe.risk.smi.model.SMI;
import tech.stabnashiamunashe.risk.smi.service.DirectorService;
import tech.stabnashiamunashe.risk.smi.service.SMIService;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/smis")
@RequiredArgsConstructor
public class SMIController {

    @Autowired
    private final SMIService smiService;
    @Autowired
    private final DirectorService directorService;

    // SMI Endpoints
    @GetMapping
    public ResponseEntity<List<SMI>> getAllSMIs() {
        return ResponseEntity.ok(smiService.getAllSMIs());
    }

    @GetMapping("/{id}")
    public ResponseEntity<SMI> getSMIById(@PathVariable Long id) {
        return ResponseEntity.ok(smiService.getSMIById(id));
    }

    @GetMapping("/my-smi")
    public ResponseEntity<SMIDto> getMySMI(Principal principal) {
        String username = principal.getName();
        SMIDto smi = smiService.getSMIByUsername(username);
        return ResponseEntity.ok(smi);
    }

    @PostMapping("/{smiId}/assign-user")
    public ResponseEntity<SMIDto> assignUserToSMI(
            @PathVariable Long smiId,
            @RequestBody AssignUserToSMIDto dto) {

        SMIDto updatedSMI = smiService.assignUserToSMI(smiId, dto.getUserId());
        return ResponseEntity.ok(updatedSMI);
    }


    @PostMapping
    public ResponseEntity<SMIDto> createSMI(@RequestBody CreateUpdateSMIDto dto) {
        return ResponseEntity.ok(smiService.createSMI(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<SMIDto> updateSMI(@PathVariable Long id, @RequestBody CreateUpdateSMIDto dto) {
        return ResponseEntity.ok(smiService.updateSMI(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSMI(@PathVariable Long id) {
        smiService.deleteSMI(id);
        return ResponseEntity.noContent().build();
    }

    // Director Endpoints (nested under SMI)
    @GetMapping("/{smiId}/directors")
    public ResponseEntity<List<DirectorDto>> getDirectorsBySMI(@PathVariable Long smiId) {
        return ResponseEntity.ok(directorService.getDirectorsBySMI(smiId));
    }

    @GetMapping("/directors/{id}")
    public ResponseEntity<DirectorDto> getDirectorById(@PathVariable Long id) {
        return ResponseEntity.ok(directorService.getDirectorById(id));
    }

    @PostMapping("/{smiId}/directors")
    public ResponseEntity<DirectorDto> createDirector(@PathVariable Long smiId, @RequestBody CreateUpdateDirectorDto dto) {
        return ResponseEntity.ok(directorService.createDirector(smiId, dto));
    }

    @PutMapping("/directors/{id}")
    public ResponseEntity<DirectorDto> updateDirector(@PathVariable Long id, @RequestBody CreateUpdateDirectorDto dto) {
        return ResponseEntity.ok(directorService.updateDirector(id, dto));
    }

    @DeleteMapping("/directors/{id}")
    public ResponseEntity<Void> deleteDirector(@PathVariable Long id) {
        directorService.deleteDirector(id);
        return ResponseEntity.noContent().build();
    }
}