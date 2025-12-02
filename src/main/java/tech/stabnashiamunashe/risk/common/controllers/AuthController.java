package tech.stabnashiamunashe.risk.common.controllers;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.LockedException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import tech.stabnashiamunashe.risk.configs.models.CreateUserRequest;
import tech.stabnashiamunashe.risk.configs.services.TokenService;
import tech.stabnashiamunashe.risk.configs.models.User;
import tech.stabnashiamunashe.risk.user_management.service.UserService;

@RestController
@RequestMapping("/auth")
@Slf4j
public class AuthController {

    private final UserService userService;

    private final TokenService tokenService;

    private final PasswordEncoder passwordEncoder;

    private final AuthenticationManager authenticationManager;

    public AuthController(UserService userService, TokenService tokenService, PasswordEncoder passwordEncoder, AuthenticationManager authenticationManager) {
        this.userService = userService;
        this.tokenService = tokenService;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
    }

    @PostMapping("/register")
//    @PreAuthorize("hasAuthority('SCOPE_RISK_MANAGER') or hasAuthority('SCOPE_ADMIN')")
    public ResponseEntity<?> register(@RequestBody CreateUserRequest createUserRequest) {
        return userService.registerUser(createUserRequest);
    }

    @PostMapping("/update-role")
//    @PreAuthorize("hasAuthority('SCOPE_RISK_MANAGER') or hasAuthority('SCOPE_ADMIN')")
    public ResponseEntity<?> updateUserRole(@RequestBody UpdateUserRoleRequest updateUserRoleRequest) {
        return userService.updateUserRole(updateUserRoleRequest);
    }

    @GetMapping("/user/details")
    public ResponseEntity<?> getUserDetailsFromToken(Authentication authentication) {

        if (authentication == null || !authentication.isAuthenticated()) {
            return ResponseEntity.status(401).body("Unauthorized");
        }

        String email = authentication.getName();

        User user = userService.findUserByEmail(email);

        if (user == null) {
            return ResponseEntity.status(404).body("User not found");
        }

        UserResponse userResponse = UserResponse.builder()
                .username(user.getUsername())
                .email(user.getEmail())
                .roles(authentication.getAuthorities().stream()
                        .map(Object::toString)
                        .toList())
                .build();


        return ResponseEntity.ok(userResponse);

    }



    @PostMapping("/login")
    public ResponseEntity<?> token(@RequestBody LoginRequest loginRequest) {
        try {
//            var user = userService.findUserByEmail(loginRequest.email());
//
//            if (userService.isAccountLocked(user.getEmail())) {
//                throw new LockedException("Account is locked. Please try again later.");
//            }

            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(loginRequest.email(), loginRequest.password())
            );

//            userService.resetFailedLoginAttempts(user.getEmail());

            LoginResponse loginResponse = LoginResponse.builder()
                    .token(tokenService.generateToken(authentication))
                    .user(
                            UserResponse.builder()
                                    .username(authentication.getName())
                                    .email(loginRequest.email())
                                    .roles(authentication.getAuthorities().stream()
                                            .map(Object::toString)
                                            .toList())
                                    .build()
                    )
                    .build();

            return ResponseEntity.ok(loginResponse);

        } catch (UsernameNotFoundException e) {

//            userService.incrementFailedLoginAttempts(loginRequest.email());

            log.warn("Failed login attempt for user: {}", loginRequest.email());

            return ResponseEntity
                    .status(404)
                    .body("User not found with email: " + loginRequest.email());

        } catch (LockedException e) {
            return ResponseEntity
                    .status(423)
                    .body("Account is locked. Please try again later.");
        } catch (AuthenticationException e) {

            log.warn("Failed login attempt for user: {}", loginRequest.email());

            return ResponseEntity
                    .status(401)
                    .body("Invalid username or password");
        }
    }

}