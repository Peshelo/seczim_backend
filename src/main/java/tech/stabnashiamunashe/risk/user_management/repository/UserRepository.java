package tech.stabnashiamunashe.risk.user_management.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import tech.stabnashiamunashe.risk.configs.models.User;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    boolean existsByEmail(String email);

    boolean existsByUsername(String username);


    List<User> findByAssignedSmiId(Long smiId);

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    Optional<User> findByEmail(String email);

    User findByUsername(String username);

    @Query("SELECT u FROM User u WHERE LOWER(u.username) LIKE %:lowerCase% OR LOWER(u.email) LIKE %:lowerCase% OR LOWER(u.firstName) LIKE %:lowerCase% OR LOWER(u.lastName) LIKE %:lowerCase% OR LOWER(u.phoneNumber) LIKE %:lowerCase%")
    Page<User> searchByTerm(String lowerCase, Pageable pageable);
}