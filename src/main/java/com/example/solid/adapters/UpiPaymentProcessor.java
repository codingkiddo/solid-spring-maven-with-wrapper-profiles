package com.example.solid.adapters;

import com.example.solid.domain.PaymentReceipt;
import com.example.solid.domain.PaymentRequest;
import com.example.solid.domain.PaymentType;
import com.example.solid.ports.PaymentProcessor;

public class UpiPaymentProcessor implements PaymentProcessor {
    @Override public PaymentReceipt charge(PaymentRequest req) {
        return new PaymentReceipt(true, "UPI-" + System.nanoTime(), "Charged via UPI");
    }
    @Override public PaymentType supportedType() { return PaymentType.UPI; }
}
