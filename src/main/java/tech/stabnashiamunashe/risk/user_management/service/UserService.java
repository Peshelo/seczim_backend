package tech.stabnashiamunashe.risk.user_management.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import tech.stabnashiamunashe.risk.common.controllers.UpdateUserRoleRequest;
import tech.stabnashiamunashe.risk.configs.models.CreateUserRequest;
import tech.stabnashiamunashe.risk.configs.models.User;
import tech.stabnashiamunashe.risk.configs.models.UserDto;
import tech.stabnashiamunashe.risk.user_management.repository.UserRepository;

import java.time.LocalDateTime;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    public User findUserByEmail(String email) {
        return userRepository.findByEmail(email).orElse(null);
    }

    public ResponseEntity<?> registerUser(CreateUserRequest createUserRequest) {
        if (userRepository.existsByEmail(createUserRequest.email())) {
            return ResponseEntity.badRequest().body("Email already exists");
        }

        userRepository.save(
                User.builder()
                        .username(createUserRequest.username())
                        .firstName(createUserRequest.firstName())
                        .lastName(createUserRequest.lastName())
                        .email(createUserRequest.email())
                        .password(passwordEncoder.encode(createUserRequest.password()))
                        .phoneNumber(createUserRequest.phoneNumber())
                        .jobTitle(createUserRequest.jobTitle())
                        .active(true)
                        .roles(createUserRequest.roles())
                        .lastLogin(LocalDateTime.now())
                        .createdAt(LocalDateTime.now())
                        .updatedAt(LocalDateTime.now())
                        .build()
        );

        return ResponseEntity.ok("User registered successfully");
    }

    public Page<UserDto> getPaginatedUsers(Pageable pageable, String searchTerm) {
        Page<User> userPage;

        if (searchTerm == null || searchTerm.trim().isEmpty()) {
            userPage = userRepository.findAll(pageable);
        } else {
            userPage = userRepository.searchByTerm(searchTerm.toLowerCase(), pageable);
        }

        return userPage.map(this::convertToDto);
    }


    private UserDto convertToDto(User user) {
        return UserDto.builder()
                .id(user.getId())
                .username(user.getUsername())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .email(user.getEmail())
                .phoneNumber(user.getPhoneNumber())
                .jobTitle(user.getJobTitle())
                .department(user.getDepartment())
//                .businessUnitId(user.getBusinessUnit() != null ? user.getBusinessUnit().getId() : null)
//                .businessUnitName(user.getBusinessUnit() != null ? user.getBusinessUnit().getName() : null)
//                .managerId(user.getManager() != null ? user.getManager().getId() : null)
//                .managerFullName(user.getManager() != null ? user.getManager().getFullName() : null)
                .active(user.getActive())
                .roles(user.getRoles())
                .lastLogin(user.getLastLogin())
                .build();
    }

//    public ResponseEntity<?> updateUserRole(UpdateUserRoleRequest updateUserRoleRequest) {
//        User user = userRepository.findByEmail(updateUserRoleRequest.email())
//                .orElseThrow(EntityNotFoundException::new);
//
//        Set<UserRole> updatedRoles = new HashSet<>(user.getRoles());
//        updatedRoles.add(updateUserRoleRequest.role());
//        user.setRoles(updatedRoles);
//
//        userRepository.save(user);
//        return ResponseEntity.ok().build();
//    }

    public ResponseEntity<?> updateUserRole(UpdateUserRoleRequest updateUserRoleRequest) {
        User user = userRepository.findByEmail(updateUserRoleRequest.email())
                .orElseThrow(EntityNotFoundException::new);

        user.setRoles(Set.of(updateUserRoleRequest.role()));

        userRepository.save(user);
        return ResponseEntity.ok().build();
    }
}
