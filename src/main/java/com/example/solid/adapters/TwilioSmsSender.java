package com.example.solid.adapters;

import com.example.solid.ports.SmsSender;
import org.springframework.stereotype.Component;

@Component
public class TwilioSmsSender implements SmsSender {
    @Override public void sendSms(String to, String message) {
        System.out.printf("[SMS] to=%s msg=%s%n", to, message);
    }
}
