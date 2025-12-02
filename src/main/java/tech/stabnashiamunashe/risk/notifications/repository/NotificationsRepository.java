package tech.stabnashiamunashe.risk.notifications.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tech.stabnashiamunashe.risk.notifications.model.Notifications;

public interface NotificationsRepository extends JpaRepository<Notifications, Long> {

    @Query("SELECT DISTINCT n FROM Notifications n JOIN n.users u WHERE " +
            "LOWER(n.title) LIKE LOWER(CONCAT('%', :searchTerm, '%')) AND " +
            "LOWER(u.email) = LOWER(:email)")
    Page<Notifications> searchByTerm(@Param("searchTerm") String searchTerm,
                                     @Param("email") String email,
                                     Pageable pageable);

    Page<Notifications> findByUsers_Email(String email, Pageable pageable);
}