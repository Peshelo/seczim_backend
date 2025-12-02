package tech.stabnashiamunashe.risk.smi.service;


import io.swagger.v3.core.util.Json;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import tech.stabnashiamunashe.risk.configs.models.User;
import tech.stabnashiamunashe.risk.smi.dtos.CreateUpdateSMIDto;
import tech.stabnashiamunashe.risk.smi.dtos.SMIDto;
import tech.stabnashiamunashe.risk.smi.model.SMI;
import tech.stabnashiamunashe.risk.smi.repository.SMIRepository;
import tech.stabnashiamunashe.risk.user_management.repository.UserRepository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SMIService {

    private final SMIRepository smiRepository;
    private final DirectorService directorService;
    private final UserRepository userRepository;

    public List<SMI> getAllSMIs() {
        return smiRepository.findAll();
    }

    public SMI getSMIById(Long id) {
        SMI smi = smiRepository.findById(id).orElseThrow(
                ()-> new RuntimeException("Error")
        );
        return smi;
    }

    public SMIDto createSMI(CreateUpdateSMIDto dto) {
        SMI smi = convertToEntity(dto);
        SMI savedSMI = smiRepository.save(smi);
        return convertToDto(savedSMI);
    }

    public SMIDto updateSMI(Long id, CreateUpdateSMIDto dto) {
        SMI smi = smiRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("SMI not found with id: " + id));

        updateEntityFromDto(smi, dto);
        SMI updatedSMI = smiRepository.save(smi);
        return convertToDto(updatedSMI);
    }

    public void deleteSMI(Long id) {
        if (!smiRepository.existsById(id)) {
            throw new RuntimeException("SMI not found with id: " + id);
        }
        smiRepository.deleteById(id);
    }

    private SMIDto convertToDto(SMI smi) {
        SMIDto dto = new SMIDto();
        dto.setId(smi.getId());
        dto.setCompanyName(smi.getCompanyName());
        dto.setRegistrationNumber(smi.getRegistrationNumber());
        dto.setFinancialEntityType(smi.getFinancialEntityType());
        dto.setCountry(smi.getCountry());
        dto.setCity(smi.getCity());
        dto.setAddress(smi.getAddress());
        dto.setDateOfIncorporation(smi.getDateOfIncorporation());
        dto.setTaxIdentificationNumber(smi.getTaxIdentificationNumber());
        dto.setWebsite(smi.getWebsite());
        dto.setContactPerson(smi.getContactPerson());
        dto.setContactEmail(smi.getContactEmail());
        dto.setContactPhone(smi.getContactPhone());
        dto.setRiskRating(smi.getRiskRating());
        dto.setRiskScore(smi.getRiskScore());
        dto.setStatus(smi.getStatus());
        dto.setNotes(smi.getNotes());
        if (smi.getDirectors() != null) {
            dto.setDirectors(smi.getDirectors().stream()
                    .map(directorService::convertToDto)
                    .collect(Collectors.toList()));
        }
        return dto;
    }

    public SMIDto assignUserToSMI(Long smiId, Long userId) {
        SMI smi = smiRepository.findById(smiId)
                .orElseThrow(() -> new EntityNotFoundException("SMI not found with id: " + smiId));

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new EntityNotFoundException("User not found with id: " + userId));

        user.setAssignedSmi(smi); // assign the SMI to the user
        userRepository.save(user); // persist changes

        return convertToDto(smi);
    }


    private SMI convertToEntity(CreateUpdateSMIDto dto) {
        return SMI.builder()
                .companyName(dto.getCompanyName())
                .registrationNumber(dto.getRegistrationNumber())
                .financialEntityType(dto.getFinancialEntityType())
                .country(dto.getCountry())
                .city(dto.getCity())
                .address(dto.getAddress())
                .dateOfIncorporation(dto.getDateOfIncorporation())
                .taxIdentificationNumber(dto.getTaxIdentificationNumber())
                .website(dto.getWebsite())
                .contactPerson(dto.getContactPerson())
                .contactEmail(dto.getContactEmail())
                .contactPhone(dto.getContactPhone())
                .riskRating(dto.getRiskRating())
                .riskScore(dto.getRiskScore())
                .status(dto.getStatus())
                .notes(dto.getNotes())
                .build();
    }

    private void updateEntityFromDto(SMI smi, CreateUpdateSMIDto dto) {
        smi.setCompanyName(dto.getCompanyName());
        smi.setRegistrationNumber(dto.getRegistrationNumber());
        smi.setFinancialEntityType(dto.getFinancialEntityType());
        smi.setCountry(dto.getCountry());
        smi.setCity(dto.getCity());
        smi.setAddress(dto.getAddress());
        smi.setDateOfIncorporation(dto.getDateOfIncorporation());
        smi.setTaxIdentificationNumber(dto.getTaxIdentificationNumber());
        smi.setWebsite(dto.getWebsite());
        smi.setContactPerson(dto.getContactPerson());
        smi.setContactEmail(dto.getContactEmail());
        smi.setContactPhone(dto.getContactPhone());
        smi.setRiskRating(dto.getRiskRating());
        smi.setRiskScore(dto.getRiskScore());
        smi.setStatus(dto.getStatus());
        smi.setNotes(dto.getNotes());
    }

    public SMIDto getSMIByUsername(String username) {
        // 1. Find the user
        User user = userRepository.findByEmail(username).orElseThrow(
                () -> new RuntimeException("User not found")
        );
        if (user == null) {
            throw new EntityNotFoundException("User not found: " + username);
        }

//        Long userId = user.getId();
//SMI smi = smiRepository.findById(user.getAssignedSmi().getId());
        // 2. Fetch SMI by userId using the custom query
//        SMI smi = smiRepository.findByUser_Id(userId)
//                .orElseThrow(() -> new EntityNotFoundException("SMI not found for user: " + username));
//        System.out.println(user);
        smiRepository.findByUser_Id(user.getId()).orElseThrow();
        return convertToDto(user.getAssignedSmi());
    }
}