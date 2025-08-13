package com.example.solid.adapters;

import com.example.solid.domain.PaymentRequest;
import com.example.solid.ports.FraudChecker;
import org.springframework.stereotype.Component;

@Component
public class BasicFraudChecker implements FraudChecker {
    @Override public void check(PaymentRequest req) {
        if (req.amountInPaise() <= 0) throw new IllegalArgumentException("Amount must be > 0");
    }
}
