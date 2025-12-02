//package tech.stabnashiamunashe.risk.notifications.service;
//
//import jakarta.mail.MessagingException;
//import jakarta.mail.internet.MimeMessage;
//import lombok.RequiredArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.mail.MailException;
//import org.springframework.mail.javamail.JavaMailSender;
//import org.springframework.mail.javamail.MimeMessageHelper;
//import org.springframework.stereotype.Service;
//import tech.stabnashiamunashe.risk.utils.constants.enums.RiskStatus;
//import tech.stabnashiamunashe.risk.notifications.model.Notifications;
//import tech.stabnashiamunashe.risk.configs.models.User;
//
//import java.time.LocalDate;
//import java.time.format.DateTimeFormatter;
//import java.util.Optional;
//import java.util.Set;
//
//@Service
//@RequiredArgsConstructor
//@Slf4j
//public class EmailService {
//
//    private final JavaMailSender mailSender;
//
//    private final NotificationsService notificationsService;
//
//    @Value("${app.mail.from.address:notifications@highground.co.zw}")
//    private String fromAddress;
//
//    @Value("${app.mail.from.name:Risk Management System}")
//    private String fromName;
//
//    public void sendRiskStatusChangeNotification(Risk risk, RiskStatus previousStatus, RiskStatus newStatus) {
//        if (!isRiskReviewerValidForEmailNotification(risk)) {
//            return;
//        }
//
//        try {
//            // Use MimeMessage instead of SimpleMailMessage
//            MimeMessage message = mailSender.createMimeMessage();
//            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");
//
//            String subject = buildEmailSubject(risk);
//            String body = buildEmailBody(risk, "A Risk has been assigned to you");
//
//            // Save notification (keep existing logic)
//            notificationsService.saveNotification(
//                    Notifications.builder()
//                            .title(subject)
//                            .message(
//                                    "The status of risk '" + risk.getTitle() + "' has been updated from " +
//                                            (previousStatus != null ? previousStatus.toString() : "N/A") +
//                                            " to " + newStatus.toString() + ". Please review the risk details."
//                            )
//                            .subTitle("Assigned Risk")
//                            .users(
//                                    Set.of(risk.getReviewer(), risk.getOwner())
//                            )
//                            .build()
//            );
//
//            // Set email properties using MimeMessageHelper
//            helper.setFrom(fromAddress, fromName);
//            helper.setTo(risk.getReviewer().getEmail().trim());
//            helper.setSubject(subject);
//            helper.setText(body, true); // true = HTML
//
//            mailSender.send(message);
//            log.info("Risk status change notification sent to {} for risk {}",
//                    risk.getReviewer().getEmail(), risk.getRiskId());
//
//        } catch (MessagingException e) {
//            log.error("Failed to send risk status change notification for risk {} - MessagingException: {}",
//                    risk.getRiskId(), e.getMessage(), e);
//        } catch (MailException e) {
//            log.error("Failed to send risk status change notification for risk {} - MailException: {}",
//                    risk.getRiskId(), e.getMessage(), e);
//        } catch (Exception e) {
//            log.error("Unexpected error sending risk notification for risk {}: {}",
//                    risk.getRiskId(), e.getMessage(), e);
//        }
//    }
//
//    public void sendRiskReviewedNotification(Risk risk) {
//        if (!isRiskReviewerValidForEmailNotification(risk)) {
//            return;
//        }
//
//        try {
//            // Use MimeMessage instead of SimpleMailMessage
//            MimeMessage message = mailSender.createMimeMessage();
//            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");
//
//            String subject = buildEmailSubject(risk);
//            String body = buildEmailBody(risk, "A Risk has been reviewed and requires your attention");
//
//            // Save notification (keep existing logic)
//            notificationsService.saveNotification(
//                    Notifications.builder()
//                            .title(subject)
//                            .message(
//                                    "A risk you are assigned to has been reviewed and requires your attention. " +
//                                            "Please log in to the Highground Risk Management System to view the details."
//                            )
//                            .subTitle("Assigned Reviewed Risk")
//                            .users(
//                                    Set.of(risk.getReviewer(), risk.getOwner())
//                            )
//                            .build()
//            );
//
//            // Set email properties using MimeMessageHelper
//            helper.setFrom(fromAddress, fromName);
//            helper.setTo(risk.getReviewer().getEmail().trim());
//            helper.setSubject(subject);
//            helper.setText(body, true); // true = HTML
//
//            mailSender.send(message);
//            log.info("Risk reviewed notification sent to {} for risk {}",
//                    risk.getReviewer().getEmail(), risk.getRiskId());
//
//        } catch (MessagingException e) {
//            log.error("Failed to send risk reviewed notification for risk {} - MessagingException: {}",
//                    risk.getRiskId(), e.getMessage(), e);
//        } catch (MailException e) {
//            log.error("Failed to send risk reviewed notification for risk {} - MailException: {}",
//                    risk.getRiskId(), e.getMessage(), e);
//        } catch (Exception e) {
//            log.error("Unexpected error sending risk reviewed notification for risk {}: {}",
//                    risk.getRiskId(), e.getMessage(), e);
//        }
//    }
//
//    public void sendReviewNotification(RiskControlRating controlRating) {
//        try {
//            // Use MimeMessage instead of SimpleMailMessage
//            MimeMessage message = mailSender.createMimeMessage();
//            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");
//
//            String subject = "Please Review this Risk Control Rating as assessment date is due";
//            String body = "A Risk has been reviewed and requires your attention";
//
//            // Save notification (keep existing logic)
//            notificationsService.saveNotification(
//                    Notifications.builder()
//                            .title(subject)
//                            .message(
//                                    "A risk control assigned to you requires your attention and needs to be reassessed. " +
//                                            "Please log in to the Highground Risk Management System to view the details."
//                            )
//                            .subTitle("Assigned Reviewed Risk")
//                            .users(
//                                    Set.of(controlRating.getRisk().getOwner())
//                            )
//                            .build()
//            );
//
//            // Set email properties using MimeMessageHelper
//            helper.setFrom(fromAddress, fromName);
//            helper.setTo(controlRating.getRisk().getReviewer().getEmail().trim());
//            helper.setSubject(subject);
//            helper.setText(body, true); // true = HTML
//
//            mailSender.send(message);
//
//        } catch (MessagingException e) {
//            log.error("Failed to send risk control rating notification for risk {} - MessagingException: {}",
//                    controlRating.getId(), e.getMessage(), e);
//        } catch (MailException e) {
//            log.error("Failed to send risk reviewed notification for risk {} - MailException: {}",
//                    controlRating.getId(), e.getMessage(), e);
//        } catch (Exception e) {
//            log.error("Unexpected error sending risk reviewed notification for risk {}: {}",
//                    controlRating.getId(), e.getMessage(), e);
//        }
//    }
//
//    // Add method to send notification to risk owner
//    public void sendRiskOwnerNotification(Risk risk, String messageText) {
//        if (!isRiskOwnerValidForEmailNotification(risk)) {
//            return;
//        }
//
//        try {
//            // Use MimeMessage instead of SimpleMailMessage
//            MimeMessage message = mailSender.createMimeMessage();
//            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");
//
//            String subject = buildEmailSubject(risk);
//            String body = buildEmailBody(risk, messageText);
//
//            // Save notification
//            notificationsService.saveNotification(
//                    Notifications.builder()
//                            .title(subject)
//                            .message(messageText)
//                            .subTitle("Risk Owner Notification")
//                            .users(Set.of(risk.getOwner()))
//                            .build()
//            );
//
//            // Set email properties using MimeMessageHelper
//            helper.setFrom(fromAddress, fromName);
//            helper.setTo(risk.getOwner().getEmail().trim());
//            helper.setSubject(subject);
//            helper.setText(body, true); // true = HTML
//
//            mailSender.send(message);
//            log.info("Risk owner notification sent to {} for risk {}",
//                    risk.getOwner().getEmail(), risk.getRiskId());
//
//        } catch (MessagingException e) {
//            log.error("Failed to send risk owner notification for risk {} - MessagingException: {}",
//                    risk.getRiskId(), e.getMessage(), e);
//        } catch (MailException e) {
//            log.error("Failed to send risk owner notification for risk {} - MailException: {}",
//                    risk.getRiskId(), e.getMessage(), e);
//        } catch (Exception e) {
//            log.error("Unexpected error sending risk owner notification for risk {}: {}",
//                    risk.getRiskId(), e.getMessage(), e);
//        }
//    }
//
//    private boolean isRiskReviewerValidForEmailNotification(Risk risk) {
//        // Check if risk is null
//        if (risk == null) {
//            log.warn("Cannot send email notification: Risk is null");
//            return false;
//        }
//
//        // Check if risk ID is available for logging
//        String riskId = risk.getRiskId() != null ? risk.getRiskId() : "UNKNOWN";
//
//        // Check if reviewer exists
//        if (risk.getReviewer() == null) {
//            log.warn("Cannot send email notification for risk {}: No reviewer assigned", riskId);
//            return false;
//        }
//
//        // Check if reviewer email exists and is not empty/blank
//        String reviewerEmail = risk.getReviewer().getEmail();
//        if (reviewerEmail == null || reviewerEmail.trim().isEmpty()) {
//            log.warn("Cannot send email notification for risk {}: Reviewer {} has no email address",
//                    riskId,
//                    risk.getReviewer().getFullName() != null ? risk.getReviewer().getFullName() : "UNKNOWN");
//            return false;
//        }
//
//        // Optional: Basic email format validation
//        if (!isValidEmail(reviewerEmail.trim())) {
//            log.warn("Cannot send email notification for risk {}: Invalid email format: {}",
//                    riskId, reviewerEmail);
//            return false;
//        }
//
//        return true;
//    }
//
//    private boolean isRiskOwnerValidForEmailNotification(Risk risk) {
//        // Check if risk is null
//        if (risk == null) {
//            log.warn("Cannot send email notification: Risk is null");
//            return false;
//        }
//
//        // Check if risk ID is available for logging
//        String riskId = risk.getRiskId() != null ? risk.getRiskId() : "UNKNOWN";
//
//        // Check if owner exists
//        if (risk.getOwner() == null) {
//            log.warn("Cannot send email notification for risk {}: No owner assigned", riskId);
//            return false;
//        }
//
//        // Check if owner email exists and is not empty/blank
//        String ownerEmail = risk.getOwner().getEmail();
//        if (ownerEmail == null || ownerEmail.trim().isEmpty()) {
//            log.warn("Cannot send email notification for risk {}: Owner {} has no email address",
//                    riskId,
//                    risk.getOwner().getFullName() != null ? risk.getOwner().getFullName() : "UNKNOWN");
//            return false;
//        }
//
//        // Optional: Basic email format validation
//        if (!isValidEmail(ownerEmail.trim())) {
//            log.warn("Cannot send email notification for risk {}: Invalid email format: {}",
//                    riskId, ownerEmail);
//            return false;
//        }
//
//        return true;
//    }
//
//    private String buildEmailSubject(Risk risk) {
//        String riskTitle = risk.getTitle() != null && !risk.getTitle().trim().isEmpty()
//                ? risk.getTitle()
//                : "Untitled Risk";
//        String riskId = risk.getRiskId() != null ? risk.getRiskId() : "UNKNOWN";
//
//        return String.format("New Risk Assigned to you : %s [%s]", riskTitle, riskId);
//    }
//
//    private String buildEmailBody(Risk risk, String message) {
//        // Safe access to reviewer name
//        String reviewerName = Optional.ofNullable(risk.getReviewer())
//                .map(User::getFullName)
//                .orElse("Reviewer");
//
//        // Safe access to risk owner name
//        String ownerName = Optional.ofNullable(risk.getOwner())
//                .map(User::getFullName)
//                .orElse("Unassigned");
//
//        // Get priority color for styling
//        String priorityColor = getPriorityColor(risk.getPriority());
//        String priorityText = Optional.ofNullable(risk.getPriority())
//                .map(Object::toString)
//                .orElse("Not Set");
//
//        return String.format("""
//        <!DOCTYPE html>
//        <html lang="en">
//        <head>
//            <meta charset="UTF-8">
//            <meta name="viewport" content="width=device-width, initial-scale=1.0">
//            <title>Risk Management Notification</title>
//        </head>
//        <body style="margin: 0; padding: 0; font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; background-color: #f5f7fa; line-height: 1.6;">
//            <div style="max-width: 600px; margin: 20px auto; background-color: #ffffff; border-radius: 12px; box-shadow: 0 4px 20px rgba(0,0,0,0.1); overflow: hidden;">
//
//                <!-- Header -->
//                <div style="background: linear-gradient(135deg, #667eea 0%%, #764ba2 100%%); padding: 30px; text-align: center;">
//                    <h1 style="color: #ffffff; margin: 0; font-size: 28px; font-weight: 300; letter-spacing: 1px;">
//                        🛡️ Risk Management System
//                    </h1>
//                    <p style="color: #e8f0fe; margin: 8px 0 0 0; font-size: 16px; opacity: 0.9;">
//                        Risk Review Notification
//                    </p>
//                </div>
//
//                <!-- Content -->
//                <div style="padding: 40px 30px;">
//                    <!-- Greeting -->
//                    <p style="font-size: 18px; color: #2c3e50; margin: 0 0 25px 0; font-weight: 500;">
//                        Dear %s,
//                    </p>
//
//                    <!-- Message -->
//                    <div style="background-color: #f8f9fa; border-left: 4px solid #667eea; padding: 20px; margin: 25px 0; border-radius: 0 8px 8px 0;">
//                        <p style="margin: 0; color: #34495e; font-size: 16px; font-style: italic;">
//                            %s
//                        </p>
//                    </div>
//
//                    <!-- Risk Details Card -->
//                    <div style="background-color: #ffffff; border: 2px solid #e9ecef; border-radius: 12px; padding: 25px; margin: 30px 0; box-shadow: 0 2px 10px rgba(0,0,0,0.05);">
//                        <h2 style="color: #2c3e50; margin: 0 0 20px 0; font-size: 22px; font-weight: 600; border-bottom: 2px solid #ecf0f1; padding-bottom: 10px;">
//                            📋 Risk Details
//                        </h2>
//
//                        <table style="width: 100%%; border-collapse: collapse;">
//                            <tr>
//                                <td style="padding: 12px 0; border-bottom: 1px solid #ecf0f1; width: 35%%; font-weight: 600; color: #34495e;">
//                                    🆔 Risk ID:
//                                </td>
//                                <td style="padding: 12px 0; border-bottom: 1px solid #ecf0f1; color: #2c3e50;">
//                                    %s
//                                </td>
//                            </tr>
//                            <tr>
//                                <td style="padding: 12px 0; border-bottom: 1px solid #ecf0f1; font-weight: 600; color: #34495e;">
//                                    📝 Title:
//                                </td>
//                                <td style="padding: 12px 0; border-bottom: 1px solid #ecf0f1; color: #2c3e50; font-weight: 500;">
//                                    %s
//                                </td>
//                            </tr>
//                            <tr>
//                                <td style="padding: 12px 0; border-bottom: 1px solid #ecf0f1; font-weight: 600; color: #34495e;">
//                                    ⚡ Priority:
//                                </td>
//                                <td style="padding: 12px 0; border-bottom: 1px solid #ecf0f1;">
//                                    <span style="background-color: %s; color: white; padding: 4px 12px; border-radius: 20px; font-size: 14px; font-weight: 500;">
//                                        %s
//                                    </span>
//                                </td>
//                            </tr>
//                            <tr>
//                                <td style="padding: 12px 0; border-bottom: 1px solid #ecf0f1; font-weight: 600; color: #34495e;">
//                                    🏷️ Category:
//                                </td>
//                                <td style="padding: 12px 0; border-bottom: 1px solid #ecf0f1; color: #2c3e50;">
//                                    %s
//                                </td>
//                            </tr>
//                            <tr>
//                                <td style="padding: 12px 0; font-weight: 600; color: #34495e;">
//                                    👤 Risk Owner:
//                                </td>
//                                <td style="padding: 12px 0; color: #2c3e50;">
//                                    %s
//                                </td>
//                            </tr>
//                        </table>
//                    </div>
//
//                    %s
//
//                    <!-- Call to Action -->
//                    <div style="background: linear-gradient(135deg, #74b9ff 0%%, #0984e3 100%%); border-radius: 12px; padding: 25px; text-align: center; margin: 30px 0;">
//                        <h3 style="color: #ffffff; margin: 0 0 15px 0; font-size: 20px; font-weight: 600;">
//                            🔍 Action Required
//                        </h3>
//                        <p style="color: #e8f4fd; margin: 0 0 20px 0; font-size: 16px;">
//                            This risk requires your immediate review and attention.
//                        </p>
//                        <a href="#" style="display: inline-block; background-color: #ffffff; color: #0984e3; padding: 12px 30px; text-decoration: none; border-radius: 25px; font-weight: 600; font-size: 16px; transition: all 0.3s ease;">
//                            📊 Review Risk Details
//                        </a>
//                    </div>
//
//                    <!-- Instructions -->
//                    <div style="background-color: #fff3cd; border: 1px solid #ffeaa7; border-radius: 8px; padding: 20px; margin: 25px 0;">
//                        <p style="margin: 0; color: #856404; font-size: 15px;">
//                            💡 <strong>Next Steps:</strong> Please log into the Risk Management System to review the updated risk details and take appropriate action.
//                        </p>
//                    </div>
//                </div>
//
//                <!-- Footer -->
//                <div style="background-color: #2c3e50; padding: 25px; text-align: center;">
//                    <p style="color: #bdc3c7; margin: 0; font-size: 14px;">
//                        Best regards,<br>
//                        <strong style="color: #ecf0f1;">Risk Management System</strong>
//                    </p>
//                    <p style="color: #95a5a6; margin: 15px 0 0 0; font-size: 12px;">
//                        This is an automated notification. Please do not reply to this email.
//                    </p>
//                </div>
//            </div>
//        </body>
//        </html>
//        """,
//                reviewerName,
//                message,
//                Optional.ofNullable(risk.getRiskId()).orElse("N/A"),
//                Optional.ofNullable(risk.getTitle()).orElse("Untitled Risk"),
//                priorityColor,
//                priorityText,
//                Optional.ofNullable(risk.getPrimaryRisk()).map(Object::toString).orElse("Not Categorized"),
//                ownerName,
//                buildDescriptionSection(risk.getDescription())
//        );
//    }
//
//    private String buildDescriptionSection(String description) {
//        if (description == null || description.trim().isEmpty()) {
//            return "";
//        }
//
//        return String.format("""
//        <!-- Description Section -->
//        <div style="background-color: #f8f9fa; border-radius: 12px; padding: 25px; margin: 25px 0;">
//            <h3 style="color: #2c3e50; margin: 0 0 15px 0; font-size: 18px; font-weight: 600;">
//                📄 Description
//            </h3>
//            <p style="margin: 0; color: #34495e; font-size: 15px; line-height: 1.7;">
//                %s
//            </p>
//        </div>
//        """,
//                description.trim()
//        );
//    }
//
//    public void sendOverdueRiskNotification(Risk risk) {
//        if (!isRiskValidForOverdueNotification(risk)) {
//            return;
//        }
//
//        try {
//            MimeMessage message = mailSender.createMimeMessage();
//            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");
//
//            String subject = buildOverdueEmailSubject(risk);
//            String body = buildOverdueEmailBody(risk);
//
//            // Save notification to database
//            notificationsService.saveNotification(
//                    Notifications.builder()
//                            .title(subject)
//                            .message(buildOverdueNotificationMessage(risk))
//                            .subTitle("Risk Overdue for Review")
//                            .users(Set.of(risk.getOwner(), risk.getReviewer()))
//                            .build()
//            );
//
//            // Send email to both owner and reviewer
//            helper.setFrom(fromAddress, fromName);
//            helper.setTo(getNotificationRecipients(risk));
//            helper.setSubject(subject);
//            helper.setText(body, true); // true = HTML
//
//            mailSender.send(message);
//            log.info("Overdue risk notification sent for risk {} to owner and reviewer",
//                    risk.getRiskId());
//
//        } catch (MessagingException e) {
//            log.error("Failed to send overdue risk notification for risk {} - MessagingException: {}",
//                    risk.getRiskId(), e.getMessage(), e);
//        } catch (MailException e) {
//            log.error("Failed to send overdue risk notification for risk {} - MailException: {}",
//                    risk.getRiskId(), e.getMessage(), e);
//        } catch (Exception e) {
//            log.error("Unexpected error sending overdue risk notification for risk {}: {}",
//                    risk.getRiskId(), e.getMessage(), e);
//        }
//    }
//
//    /**
//     * Send overdue notification to specific user (for bulk operations)
//     */
//    public void sendOverdueRiskNotificationToUser(Risk risk, User user) {
//        if (!isUserValidForEmailNotification(user)) {
//            return;
//        }
//
//        try {
//            MimeMessage message = mailSender.createMimeMessage();
//            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");
//
//            String subject = buildOverdueEmailSubject(risk);
//            String body = buildOverdueEmailBodyForUser(risk, user);
//
//            // Save notification to database for specific user
//            notificationsService.saveNotification(
//                    Notifications.builder()
//                            .title(subject)
//                            .message(buildOverdueNotificationMessage(risk))
//                            .subTitle("Risk Overdue for Review")
//                            .users(Set.of(user))
//                            .build()
//            );
//
//            // Set email properties
//            helper.setFrom(fromAddress, fromName);
//            helper.setTo(user.getEmail().trim());
//            helper.setSubject(subject);
//            helper.setText(body, true);
//
//            mailSender.send(message);
//            log.info("Overdue risk notification sent to {} for risk {}",
//                    user.getEmail(), risk.getRiskId());
//
//        } catch (MessagingException e) {
//            log.error("Failed to send overdue risk notification to {} for risk {} - MessagingException: {}",
//                    user.getEmail(), risk.getRiskId(), e.getMessage(), e);
//        } catch (MailException e) {
//            log.error("Failed to send overdue risk notification to {} for risk {} - MailException: {}",
//                    user.getEmail(), risk.getRiskId(), e.getMessage(), e);
//        } catch (Exception e) {
//            log.error("Unexpected error sending overdue risk notification to {} for risk {}: {}",
//                    user.getEmail(), risk.getRiskId(), e.getMessage(), e);
//        }
//    }
//
//    /**
//     * Send upcoming review reminder (for risks due in next few days)
//     */
//    public void sendReviewReminderNotification(Risk risk, int daysUntilDue) {
//        if (!isRiskValidForOverdueNotification(risk)) {
//            return;
//        }
//
//        try {
//            MimeMessage message = mailSender.createMimeMessage();
//            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");
//
//            String subject = buildReminderEmailSubject(risk, daysUntilDue);
//            String body = buildReminderEmailBody(risk, daysUntilDue);
//
//            // Save notification to database
//            notificationsService.saveNotification(
//                    Notifications.builder()
//                            .title(subject)
//                            .message(buildReminderNotificationMessage(risk, daysUntilDue))
//                            .subTitle("Risk Review Reminder")
//                            .users(Set.of(risk.getOwner(), risk.getReviewer()))
//                            .build()
//            );
//
//            // Send email
//            helper.setFrom(fromAddress, fromName);
//            helper.setTo(getNotificationRecipients(risk));
//            helper.setSubject(subject);
//            helper.setText(body, true);
//
//            mailSender.send(message);
//            log.info("Review reminder notification sent for risk {} (due in {} days)",
//                    risk.getRiskId(), daysUntilDue);
//
//        } catch (Exception e) {
//            log.error("Failed to send review reminder notification for risk {}: {}",
//                    risk.getRiskId(), e.getMessage(), e);
//        }
//    }
//
//    // ============ PRIVATE HELPER METHODS ============
//
//    private boolean isRiskValidForOverdueNotification(Risk risk) {
//        if (risk == null) {
//            log.warn("Cannot send overdue notification: Risk is null");
//            return false;
//        }
//
//        String riskId = risk.getRiskId() != null ? risk.getRiskId() : "UNKNOWN";
//
//        // Check if risk has valid owner and reviewer
//        if (risk.getOwner() == null && risk.getReviewer() == null) {
//            log.warn("Cannot send overdue notification for risk {}: No owner or reviewer assigned", riskId);
//            return false;
//        }
//
//        // Check if at least one valid recipient exists
//        boolean hasValidRecipient = false;
//        if (risk.getOwner() != null && isUserValidForEmailNotification(risk.getOwner())) {
//            hasValidRecipient = true;
//        }
//        if (risk.getReviewer() != null && isUserValidForEmailNotification(risk.getReviewer())) {
//            hasValidRecipient = true;
//        }
//
//        if (!hasValidRecipient) {
//            log.warn("Cannot send overdue notification for risk {}: No valid email recipients", riskId);
//            return false;
//        }
//
//        return true;
//    }
//
//    private boolean isUserValidForEmailNotification(User user) {
//        if (user == null) {
//            return false;
//        }
//
//        String userEmail = user.getEmail();
//        if (userEmail == null || userEmail.trim().isEmpty()) {
//            log.warn("Cannot send email notification: User {} has no email address",
//                    user.getFullName() != null ? user.getFullName() : "UNKNOWN");
//            return false;
//        }
//
//        return isValidEmail(userEmail.trim());
//    }
//
//    private String[] getNotificationRecipients(Risk risk) {
//        java.util.List<String> recipients = new java.util.ArrayList<>();
//
//        if (risk.getOwner() != null && isUserValidForEmailNotification(risk.getOwner())) {
//            recipients.add(risk.getOwner().getEmail().trim());
//        }
//        if (risk.getReviewer() != null && isUserValidForEmailNotification(risk.getReviewer())) {
//            recipients.add(risk.getReviewer().getEmail().trim());
//        }
//
//        return recipients.toArray(new String[0]);
//    }
//
//    private String buildOverdueEmailSubject(Risk risk) {
//        String riskTitle = risk.getTitle() != null && !risk.getTitle().trim().isEmpty()
//                ? risk.getTitle()
//                : "Untitled Risk";
//        String riskId = risk.getRiskId() != null ? risk.getRiskId() : "UNKNOWN";
//
//        return String.format("🚨 RISK OVERDUE: %s [%s]", riskTitle, riskId);
//    }
//
//    private String buildReminderEmailSubject(Risk risk, int daysUntilDue) {
//        String riskTitle = risk.getTitle() != null && !risk.getTitle().trim().isEmpty()
//                ? risk.getTitle()
//                : "Untitled Risk";
//        String riskId = risk.getRiskId() != null ? risk.getRiskId() : "UNKNOWN";
//
//        if (daysUntilDue == 0) {
//            return String.format("⚠️ Risk Due Today: %s [%s]", riskTitle, riskId);
//        } else {
//            return String.format("🔔 Risk Due in %d Days: %s [%s]", daysUntilDue, riskTitle, riskId);
//        }
//    }
//
//    private String buildOverdueEmailBody(Risk risk) {
//        return buildOverdueEmailTemplate(risk, "OVERDUE",
//                "This risk is now <strong>OVERDUE</strong> for review. The review date has passed and immediate action is required.",
//                "#dc3545", "🚨");
//    }
//
//    private String buildOverdueEmailBodyForUser(Risk risk, User user) {
//        String userName = Optional.ofNullable(user.getFullName()).orElse("User");
//
//        return buildOverdueEmailTemplate(risk, "OVERDUE",
//                String.format("Dear %s,<br><br>This risk is now <strong>OVERDUE</strong> for review. The review date has passed and immediate action is required.", userName),
//                "#dc3545", "🚨");
//    }
//
//    private String buildReminderEmailBody(Risk risk, int daysUntilDue) {
//        String urgencyLevel = daysUntilDue == 0 ? "TODAY" : "SOON";
//        String message = daysUntilDue == 0
//                ? "This risk is <strong>due for review TODAY</strong>. Please ensure it is reviewed before the end of the day."
//                : String.format("This risk is due for review in <strong>%d day%s</strong>. Please plan accordingly.",
//                daysUntilDue, daysUntilDue == 1 ? "" : "s");
//
//        String color = daysUntilDue == 0 ? "#fd7e14" : "#ffc107";
//        String icon = daysUntilDue == 0 ? "⚠️" : "🔔";
//
//        return buildOverdueEmailTemplate(risk, urgencyLevel, message, color, icon);
//    }
//
//    private String buildOverdueEmailTemplate(Risk risk, String urgencyLevel, String message, String color, String icon) {
//        String reviewerName = Optional.ofNullable(risk.getReviewer())
//                .map(User::getFullName)
//                .orElse("Reviewer");
//
//        String ownerName = Optional.ofNullable(risk.getOwner())
//                .map(User::getFullName)
//                .orElse("Unassigned");
//
//        String priorityColor = getPriorityColor(risk.getPriority());
//        String priorityText = Optional.ofNullable(risk.getPriority())
//                .map(Object::toString)
//                .orElse("Not Set");
//
//        String reviewDate = risk.getReviewDate() != null
//                ? risk.getReviewDate().format(DateTimeFormatter.ofPattern("MMM dd, yyyy"))
//                : "Not Set";
//
//        String overdueDays = risk.getReviewDate() != null
//                ? String.valueOf(java.time.temporal.ChronoUnit.DAYS.between(risk.getReviewDate(), LocalDate.now()))
//                : "N/A";
//
//        return String.format("""
//        <!DOCTYPE html>
//        <html lang="en">
//        <head>
//            <meta charset="UTF-8">
//            <meta name="viewport" content="width=device-width, initial-scale=1.0">
//            <title>Risk Overdue Notification</title>
//        </head>
//        <body style="margin: 0; padding: 0; font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; background-color: #f5f7fa; line-height: 1.6;">
//            <div style="max-width: 600px; margin: 20px auto; background-color: #ffffff; border-radius: 12px; box-shadow: 0 4px 20px rgba(0,0,0,0.1); overflow: hidden;">
//
//                <!-- Header with urgency color -->
//                <div style="background: %s; padding: 30px; text-align: center;">
//                    <h1 style="color: #ffffff; margin: 0; font-size: 28px; font-weight: 300; letter-spacing: 1px;">
//                        %s Risk Review %s
//                    </h1>
//                    <p style="color: #e8f0fe; margin: 8px 0 0 0; font-size: 16px; opacity: 0.9;">
//                        Immediate Attention Required
//                    </p>
//                </div>
//
//                <!-- Content -->
//                <div style="padding: 40px 30px;">
//                    <!-- Urgency Alert -->
//                    <div style="background-color: #fff3cd; border: 2px solid #ffc107; border-radius: 12px; padding: 20px; margin: 0 0 25px 0;">
//                        <p style="margin: 0; color: #856404; font-size: 16px; font-weight: 500;">
//                            %s
//                        </p>
//                    </div>
//
//                    <!-- Risk Details Card -->
//                    <div style="background-color: #ffffff; border: 2px solid #e9ecef; border-radius: 12px; padding: 25px; margin: 30px 0; box-shadow: 0 2px 10px rgba(0,0,0,0.05);">
//                        <h2 style="color: #2c3e50; margin: 0 0 20px 0; font-size: 22px; font-weight: 600; border-bottom: 2px solid #ecf0f1; padding-bottom: 10px;">
//                            📋 Risk Details
//                        </h2>
//
//                        <table style="width: 100%%; border-collapse: collapse;">
//                            <tr>
//                                <td style="padding: 12px 0; border-bottom: 1px solid #ecf0f1; width: 35%%; font-weight: 600; color: #34495e;">
//                                    🆔 Risk ID:
//                                </td>
//                                <td style="padding: 12px 0; border-bottom: 1px solid #ecf0f1; color: #2c3e50;">
//                                    %s
//                                </td>
//                            </tr>
//                            <tr>
//                                <td style="padding: 12px 0; border-bottom: 1px solid #ecf0f1; font-weight: 600; color: #34495e;">
//                                    📝 Title:
//                                </td>
//                                <td style="padding: 12px 0; border-bottom: 1px solid #ecf0f1; color: #2c3e50; font-weight: 500;">
//                                    %s
//                                </td>
//                            </tr>
//                            <tr>
//                                <td style="padding: 12px 0; border-bottom: 1px solid #ecf0f1; font-weight: 600; color: #34495e;">
//                                    📅 Review Date:
//                                </td>
//                                <td style="padding: 12px 0; border-bottom: 1px solid #ecf0f1; color: #2c3e50;">
//                                    %s
//                                </td>
//                            </tr>
//                            <tr>
//                                <td style="padding: 12px 0; border-bottom: 1px solid #ecf0f1; font-weight: 600; color: #34495e;">
//                                    ⏰ Days Overdue:
//                                </td>
//                                <td style="padding: 12px 0; border-bottom: 1px solid #ecf0f1; color: #dc3545; font-weight: 500;">
//                                    %s days
//                                </td>
//                            </tr>
//                            <tr>
//                                <td style="padding: 12px 0; border-bottom: 1px solid #ecf0f1; font-weight: 600; color: #34495e;">
//                                    ⚡ Priority:
//                                </td>
//                                <td style="padding: 12px 0; border-bottom: 1px solid #ecf0f1;">
//                                    <span style="background-color: %s; color: white; padding: 4px 12px; border-radius: 20px; font-size: 14px; font-weight: 500;">
//                                        %s
//                                    </span>
//                                </td>
//                            </tr>
//                            <tr>
//                                <td style="padding: 12px 0; border-bottom: 1px solid #ecf0f1; font-weight: 600; color: #34495e;">
//                                    👤 Risk Owner:
//                                </td>
//                                <td style="padding: 12px 0; border-bottom: 1px solid #ecf0f1; color: #2c3e50;">
//                                    %s
//                                </td>
//                            </tr>
//                            <tr>
//                                <td style="padding: 12px 0; font-weight: 600; color: #34495e;">
//                                    👥 Reviewer:
//                                </td>
//                                <td style="padding: 12px 0; color: #2c3e50;">
//                                    %s
//                                </td>
//                            </tr>
//                        </table>
//                    </div>
//
//                    <!-- Call to Action -->
//                    <div style="background: %s; border-radius: 12px; padding: 25px; text-align: center; margin: 30px 0;">
//                        <h3 style="color: #ffffff; margin: 0 0 15px 0; font-size: 20px; font-weight: 600;">
//                            🔍 Immediate Action Required
//                        </h3>
//                        <p style="color: #e8f4fd; margin: 0 0 20px 0; font-size: 16px;">
//                            Please review this risk immediately and update its status.
//                        </p>
//                        <a href="#" style="display: inline-block; background-color: #ffffff; color: %s; padding: 12px 30px; text-decoration: none; border-radius: 25px; font-weight: 600; font-size: 16px; transition: all 0.3s ease;">
//                            📊 Review Risk Now
//                        </a>
//                    </div>
//                </div>
//
//                <!-- Footer -->
//                <div style="background-color: #2c3e50; padding: 25px; text-align: center;">
//                    <p style="color: #bdc3c7; margin: 0; font-size: 14px;">
//                        Best regards,<br>
//                        <strong style="color: #ecf0f1;">Risk Management System</strong>
//                    </p>
//                    <p style="color: #95a5a6; margin: 15px 0 0 0; font-size: 12px;">
//                        This is an automated notification. Please do not reply to this email.
//                    </p>
//                </div>
//            </div>
//        </body>
//        </html>
//        """, color, icon, urgencyLevel, message,
//                Optional.ofNullable(risk.getRiskId()).orElse("N/A"),
//                Optional.ofNullable(risk.getTitle()).orElse("Untitled Risk"),
//                reviewDate, overdueDays, priorityColor, priorityText,
//                ownerName, reviewerName, color, color);
//    }
//
//    private String buildOverdueNotificationMessage(Risk risk) {
//        String overdueDays = risk.getReviewDate() != null
//                ? String.valueOf(java.time.temporal.ChronoUnit.DAYS.between(risk.getReviewDate(), LocalDate.now()))
//                : "N/A";
//
//        return String.format(
//                "Risk '%s' (ID: %s) is overdue for review by %s days. Review date was %s. Please review and update the risk status.",
//                risk.getTitle(),
//                risk.getRiskId(),
//                overdueDays,
//                risk.getReviewDate() != null ? risk.getReviewDate().toString() : "N/A"
//        );
//    }
//
//    private String buildReminderNotificationMessage(Risk risk, int daysUntilDue) {
//        if (daysUntilDue == 0) {
//            return String.format(
//                    "Risk '%s' (ID: %s) is due for review TODAY. Please ensure it is reviewed before the end of the day.",
//                    risk.getTitle(),
//                    risk.getRiskId()
//            );
//        } else {
//            return String.format(
//                    "Risk '%s' (ID: %s) is due for review in %d day%s. Please plan accordingly.",
//                    risk.getTitle(),
//                    risk.getRiskId(),
//                    daysUntilDue,
//                    daysUntilDue == 1 ? "" : "s"
//            );
//        }
//    }
//
//    // Keep your existing helper methods (isValidEmail, getPriorityColor, etc.)
//    private boolean isValidEmail(String email) {
//        return email != null &&
//                email.contains("@") &&
//                email.contains(".") &&
//                !email.startsWith("@") &&
//                !email.endsWith("@") &&
//                email.length() > 5;
//    }
//
//    private String getPriorityColor(Object priority) {
//        if (priority == null) return "#6c757d";
//        String priorityStr = priority.toString().toLowerCase();
//        return switch (priorityStr) {
//            case "critical", "high" -> "#dc3545";
//            case "medium" -> "#fd7e14";
//            case "low" -> "#28a745";
//            default -> "#6c757d";
//        };
//    }
//}