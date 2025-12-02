package tech.stabnashiamunashe.risk.smi.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tech.stabnashiamunashe.risk.smi.dtos.CreateUpdateDirectorDto;
import tech.stabnashiamunashe.risk.smi.dtos.DirectorDto;
import tech.stabnashiamunashe.risk.smi.model.Director;
import tech.stabnashiamunashe.risk.smi.model.SMI;
import tech.stabnashiamunashe.risk.smi.repository.DirectorRepository;
import tech.stabnashiamunashe.risk.smi.repository.SMIRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DirectorService {

    private final DirectorRepository directorRepository;
    private final SMIRepository smiRepository;

    public List<DirectorDto> getDirectorsBySMI(Long smiId) {
        return directorRepository.findBySmiId(smiId).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public DirectorDto getDirectorById(Long id) {
        Director director = directorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Director not found with id: " + id));
        return convertToDto(director);
    }

    public DirectorDto createDirector(Long smiId, CreateUpdateDirectorDto dto) {
        SMI smi = smiRepository.findById(smiId)
                .orElseThrow(() -> new RuntimeException("SMI not found with id: " + smiId));

        Director director = convertToEntity(dto);
        director.setSmi(smi);

        Director savedDirector = directorRepository.save(director);
        return convertToDto(savedDirector);
    }

    public DirectorDto updateDirector(Long id, CreateUpdateDirectorDto dto) {
        Director director = directorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Director not found with id: " + id));

        updateEntityFromDto(director, dto);
        Director updatedDirector = directorRepository.save(director);
        return convertToDto(updatedDirector);
    }

    public void deleteDirector(Long id) {
        if (!directorRepository.existsById(id)) {
            throw new RuntimeException("Director not found with id: " + id);
        }
        directorRepository.deleteById(id);
    }

    public DirectorDto convertToDto(Director director) {
        DirectorDto dto = new DirectorDto();
        dto.setId(director.getId());
        dto.setFullName(director.getFullName());
        dto.setIdNumber(director.getIdNumber());
        dto.setPassportNumber(director.getPassportNumber());
        dto.setNationality(director.getNationality());
        dto.setPosition(director.getPosition());
        dto.setShareholdingPercentage(director.getShareholdingPercentage());
        dto.setAppointmentDate(director.getAppointmentDate());
        dto.setDateOfBirth(director.getDateOfBirth());
        dto.setResidentialAddress(director.getResidentialAddress());
        dto.setEmail(director.getEmail());
        dto.setPhoneNumber(director.getPhoneNumber());
        dto.setIsPEP(director.getIsPEP());
        dto.setPepDetails(director.getPepDetails());
        dto.setHasCriminalRecord(director.getHasCriminalRecord());
        dto.setCriminalRecordDetails(director.getCriminalRecordDetails());
        dto.setProfessionalQualifications(director.getProfessionalQualifications());
        dto.setYearsOfExperience(director.getYearsOfExperience());
        dto.setSmiId(director.getSmi() != null ? director.getSmi().getId() : null);
        return dto;
    }

    private Director convertToEntity(CreateUpdateDirectorDto dto) {
        return Director.builder()
                .fullName(dto.getFullName())
                .idNumber(dto.getIdNumber())
                .passportNumber(dto.getPassportNumber())
                .nationality(dto.getNationality())
                .position(dto.getPosition())
                .shareholdingPercentage(dto.getShareholdingPercentage())
                .appointmentDate(dto.getAppointmentDate())
                .dateOfBirth(dto.getDateOfBirth())
                .residentialAddress(dto.getResidentialAddress())
                .email(dto.getEmail())
                .phoneNumber(dto.getPhoneNumber())
                .isPEP(dto.getIsPEP())
                .pepDetails(dto.getPepDetails())
                .hasCriminalRecord(dto.getHasCriminalRecord())
                .criminalRecordDetails(dto.getCriminalRecordDetails())
                .professionalQualifications(dto.getProfessionalQualifications())
                .yearsOfExperience(dto.getYearsOfExperience())
                .build();
    }

    private void updateEntityFromDto(Director director, CreateUpdateDirectorDto dto) {
        director.setFullName(dto.getFullName());
        director.setIdNumber(dto.getIdNumber());
        director.setPassportNumber(dto.getPassportNumber());
        director.setNationality(dto.getNationality());
        director.setPosition(dto.getPosition());
        director.setShareholdingPercentage(dto.getShareholdingPercentage());
        director.setAppointmentDate(dto.getAppointmentDate());
        director.setDateOfBirth(dto.getDateOfBirth());
        director.setResidentialAddress(dto.getResidentialAddress());
        director.setEmail(dto.getEmail());
        director.setPhoneNumber(dto.getPhoneNumber());
        director.setIsPEP(dto.getIsPEP());
        director.setPepDetails(dto.getPepDetails());
        director.setHasCriminalRecord(dto.getHasCriminalRecord());
        director.setCriminalRecordDetails(dto.getCriminalRecordDetails());
        director.setProfessionalQualifications(dto.getProfessionalQualifications());
        director.setYearsOfExperience(dto.getYearsOfExperience());
    }
}