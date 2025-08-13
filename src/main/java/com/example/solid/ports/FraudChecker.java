package com.example.solid.ports;

import com.example.solid.domain.PaymentRequest;

public interface FraudChecker {
    void check(PaymentRequest req);
}
