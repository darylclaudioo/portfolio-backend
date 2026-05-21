package com.portfolio.portfolio_backend.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import com.portfolio.portfolio_backend.domain.entity.ContactMessage;

@Slf4j
@Service
@RequiredArgsConstructor
public class EmailService {

    private final JavaMailSender mailSender;

    @Value("${app.mail.to}")
    private String mailTo;

    @Async
    public void sendContactNotification(ContactMessage msg) {
        try {
            var email = new SimpleMailMessage();
            email.setTo(mailTo);
            email.setSubject("[Portfolio] New message from " + msg.getName());
            email.setText("""
                    Name:    %s
                    Email:   %s
                    Subject: %s
                    
                    %s
                    """.formatted(msg.getName(), msg.getEmail(),
                            msg.getSubject(), msg.getMessage()));
            mailSender.send(email);
        } catch (Exception e) {
            log.error("Failed to send email notification: {}", e.getMessage());
        }
    }
}