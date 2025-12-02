//package tech.stabnashiamunashe.risk.configs.services.cronjobs;
//
//import lombok.RequiredArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.scheduling.annotation.Scheduled;
//import org.springframework.stereotype.Component;
//import tech.stabnashiamunashe.risk.notifications.service.EmailService;
//
//import java.time.LocalDate;
//
//@Slf4j
//@Component
//@RequiredArgsConstructor
//public class ReviewNotificationScheduler {
//
//    private final EmailService emailService;
//
//    private final RiskControlRatingRepository riskControlRatingRepository;
//
//    // Run every day at 9:00 AM
//    @Scheduled(cron = "0 0 9 * * ?")
//    public void sendDailyReviewNotifications() {
//        log.info("Starting daily review notification job...");
//
//        try {
//            for (var rating : riskControlRatingRepository.findAllWithReviewDateOn(LocalDate.now())) {
//                log.debug("Risk Control Rating ID: {}, Next Review Date: {}",
//                        rating.getId(), rating.getNextReviewDate());
//
//                emailService.sendReviewNotification(rating);
//            }
//
//            log.info("Daily review notification job completed successfully");
//        } catch (Exception e) {
//            log.error("Daily review notification job failed", e);
//        }
//    }
//
//    // Optional: Additional cron for testing - run every minute
//    // @Scheduled(cron = "0 * * * * ?")
//    public void sendTestNotifications() {
//        log.debug("Test notification job running...");
////        reviewNotificationService.sendReviewDateNotifications();
//    }
//}