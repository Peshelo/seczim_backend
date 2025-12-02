//package tech.stabnashiamunashe.risk.configs.services.cronjobs;
//
//import lombok.RequiredArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.scheduling.annotation.Scheduled;
//import org.springframework.stereotype.Service;
//import org.springframework.transaction.annotation.Transactional;
//import tech.stabnashiamunashe.risk.utils.constants.enums.RiskStatus;
//import tech.stabnashiamunashe.risk.notifications.service.EmailService;
//
//import java.time.LocalDate;
//import java.util.ArrayList;
//import java.util.List;
//
//@Slf4j
//@Service
//@RequiredArgsConstructor
//public class RiskStatusUpdateCronService {
//
//    private final RiskRepository riskRepository;
//    private final EmailService emailService;
//
//    /**
//     * Runs every day at 6:00 AM to update overdue risks
//     */
//    @Scheduled(cron = "0 0 6 * * ?")
//    @Transactional
//    public void updateOverdueRisks() {
//        log.info("Starting overdue risk status update cron job...");
//
//        LocalDate today = LocalDate.now();
//        int updatedCount = 0;
//        List<Risk> newlyOverdueRisks = new ArrayList<>();
//
//        try {
//            List<Risk> overdueRisks = riskRepository.findRisksDueForReview(
//                    today,
//                    List.of(RiskStatus.OPEN)
//            );
//
//            for (Risk risk : overdueRisks) {
//                if (shouldMarkAsOverdue(risk, today)) {
//                    RiskStatus previousStatus = risk.getStatus();
//                    risk.setStatus(RiskStatus.OVERDUE);
//                    newlyOverdueRisks.add(risk);
//                    updatedCount++;
//
//                    log.info("Marked risk {} as OVERDUE. Previous status: {}, Review date: {}",
//                            risk.getRiskId(), previousStatus, risk.getReviewDate());
//                }
//            }
//
//            if (updatedCount > 0) {
//                riskRepository.saveAll(overdueRisks);
//
//                // Send email notifications for newly overdue risks
//                for (Risk risk : newlyOverdueRisks) {
//                    try {
//                        emailService.sendOverdueRiskNotification(risk);
//                    } catch (Exception e) {
//                        log.error("Failed to send overdue notification for risk {}: {}",
//                                risk.getRiskId(), e.getMessage());
//                    }
//                }
//
//                log.info("Successfully updated {} risks to OVERDUE status and sent notifications", updatedCount);
//            } else {
//                log.info("No risks required status update to OVERDUE");
//            }
//
//        } catch (Exception e) {
//            log.error("Error during overdue risk status update cron job", e);
//        }
//    }
//    /**
//     * Additional method to handle risks that need immediate review
//     * Runs every hour during business hours (8 AM - 6 PM)
//     */
//    @Scheduled(cron = "0 0 8-18 * * ?") // Every hour from 8 AM to 6 PM
//    @Transactional
//    public void checkImmediateOverdueRisks() {
//        log.debug("Checking for immediately overdue risks...");
//
//        LocalDate today = LocalDate.now();
//        int updatedCount = 0;
//
//        try {
//            // Find risks that became overdue today
//            List<Risk> immediateOverdueRisks = riskRepository.findRisksWithReviewDate(today);
//
//            for (Risk risk : immediateOverdueRisks) {
//                if (isEligibleForOverdue(risk)) {
//                    risk.setStatus(RiskStatus.OVERDUE);
//                    updatedCount++;
//                    log.info("Marked risk {} as OVERDUE - review date is today", risk.getRiskId());
//                }
//            }
//
//            if (updatedCount > 0) {
//                riskRepository.saveAll(immediateOverdueRisks);
//                log.info("Updated {} risks to OVERDUE status (immediate review)", updatedCount);
//            }
//
//        } catch (Exception e) {
//            log.error("Error during immediate overdue risk check", e);
//        }
//    }
//
//    private boolean shouldMarkAsOverdue(Risk risk, LocalDate today) {
//        return risk.getReviewDate() != null &&
//                risk.getReviewDate().isBefore(today) &&
//                isEligibleForOverdue(risk);
//    }
//
//    private boolean isEligibleForOverdue(Risk risk) {
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//        return risk.getStatus() == RiskStatus.OPEN;
//    }
//}