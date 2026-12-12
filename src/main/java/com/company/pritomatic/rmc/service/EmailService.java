
package com.company.pritomatic.rmc.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.MailException;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class EmailService {

    private final JavaMailSender mailSender;

    @Value("${app.mail.from}")
    private String fromEmail;

    @Value("${app.mail.sender-name}")
    private String senderName;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void sendUserCredentials(
            String recipientEmail,
            String username,
            String password) {

        log.info("Starting email delivery. Recipient: {}, Username: {}",
                recipientEmail, username);

        SimpleMailMessage message = new SimpleMailMessage();

        message.setFrom(fromEmail);
        message.setTo(recipientEmail);
        message.setSubject("Welcome to Pritomatic RMC - Account Created");

        message.setText(
                "Hello,\n\n" +
                        "Your Pritomatic RMC account has been successfully created.\n\n" +
                        "Here are your login credentials:\n\n" +
                        "Username: " + username + "\n" +
                        "Temporary Password: " + password + "\n\n" +
                        "Please login and change your password immediately.\n\n" +
                        "Regards,\n" +
                        senderName + " Team"
        );

        try {
            log.info("Sending email through Brevo SMTP. From: {}", fromEmail);

            mailSender.send(message);

            log.info("Email submitted successfully to SMTP server. Recipient: {}",
                    recipientEmail);

        } catch (MailException ex) {

            log.error("Failed to send email to {}. Error: {}",
                    recipientEmail, ex.getMessage(), ex);

            throw new IllegalStateException(
                    "Unable to send account credentials email.", ex
            );
        }
    }

    public void sendPasswordResetEmail(
            String recipientEmail,
            String username,
            String newPassword) {

        log.info("Starting password reset email delivery. Recipient: {}, Username: {}",
                recipientEmail, username);

        SimpleMailMessage message = new SimpleMailMessage();

        message.setFrom(fromEmail);
        message.setTo(recipientEmail);
        message.setSubject("Pritomatic RMC - Password Reset");

        message.setText(
                "Hello,\n\n" +
                        "Your Pritomatic RMC account password has been reset.\n\n" +
                        "Username: " + username + "\n" +
                        "New Password: " + newPassword + "\n\n" +
                        "Please login and change your password immediately.\n\n" +
                        "If you did not request this, please contact support right away.\n\n" +
                        "Regards,\n" +
                        senderName + " Team"
        );

        try {
            log.info("Sending password reset email through Brevo SMTP. From: {}", fromEmail);

            mailSender.send(message);

            log.info("Password reset email submitted successfully to SMTP server. Recipient: {}",
                    recipientEmail);

        } catch (MailException ex) {

            log.error("Failed to send password reset email to {}. Error: {}",
                    recipientEmail, ex.getMessage(), ex);

            throw new IllegalStateException(
                    "Unable to send password reset email.", ex
            );
        }
    }
}
