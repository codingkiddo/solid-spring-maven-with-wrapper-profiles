package com.example.solid.adapters;

import com.example.solid.ports.EmailSender;
import org.springframework.stereotype.Component;

@Component
public class SmtpEmailSender implements EmailSender {
    @Override public void sendEmail(String to, String subject, String body) {
        System.out.printf("[Email] to=%s subject=%s body=%s%n", to, subject, body);
    }
}
