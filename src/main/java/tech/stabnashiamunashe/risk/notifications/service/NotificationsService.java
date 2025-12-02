package tech.stabnashiamunashe.risk.notifications.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.stabnashiamunashe.risk.configs.models.User;
import tech.stabnashiamunashe.risk.notifications.dto.NotificationDto;
import tech.stabnashiamunashe.risk.notifications.model.Notifications;
import tech.stabnashiamunashe.risk.notifications.repository.NotificationsRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class NotificationsService {

    private final NotificationsRepository notificationsRepository;

    @Transactional(readOnly = true)
    public Page<NotificationDto> getPaginatedNotifications(Authentication authentication,Pageable pageable, String searchTerm) {
        Page<Notifications> notificationsPage;

        if (searchTerm == null || searchTerm.trim().isEmpty()) {
            notificationsPage = notificationsRepository.findByUsers_Email(authentication.getName(), pageable);
        } else {
            notificationsPage = notificationsRepository.searchByTerm(searchTerm,authentication.getName() , pageable);
        }

        return notificationsPage.map(this::convertToDto);
    }

    public void saveNotification(Notifications notification) {
        notificationsRepository.save(notification);
    }

    private NotificationDto convertToDto(Notifications notification) {
        return NotificationDto.builder()
                .id(notification.getId())
                .title(notification.getTitle())
                .message(notification.getMessage())
                .subTitle(notification.getSubTitle())
                .userEmails(
                        notification.getUsers() != null ?
                                notification.getUsers().stream()
                                        .map(User::getEmail)
                                        .collect(Collectors.toList()) :
                                List.of()
                )
                .build();
    }
}
