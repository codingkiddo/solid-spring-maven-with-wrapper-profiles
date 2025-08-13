package com.example.solid.ports;

import com.example.solid.domain.PaymentReceipt;
import com.example.solid.domain.PaymentRequest;
import com.example.solid.domain.PaymentType;

public interface PaymentProcessor {
    PaymentReceipt charge(PaymentRequest req);
    PaymentType supportedType();
}
