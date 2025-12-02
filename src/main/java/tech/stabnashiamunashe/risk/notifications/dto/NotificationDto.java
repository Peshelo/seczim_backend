package tech.stabnashiamunashe.risk.notifications.dto;

import lombok.Builder;

import java.util.List;

@Builder
public record NotificationDto(
        Long id,
        String title,
        String subTitle,

        List<String> userEmails,
        String message
) {
}
