package com.example.solid.adapters;

import com.example.solid.domain.PaymentReceipt;
import com.example.solid.domain.PaymentRequest;
import com.example.solid.domain.PaymentType;
import com.example.solid.ports.PaymentProcessor;

public class LoggingPaymentProcessor implements PaymentProcessor {
    private final PaymentProcessor delegate;
    public LoggingPaymentProcessor(PaymentProcessor delegate) { this.delegate = delegate; }

    @Override public PaymentReceipt charge(PaymentRequest req) {
        System.out.printf("[Pay] start type=%s amount=%d%n", req.type(), req.amountInPaise());
        PaymentReceipt receipt = delegate.charge(req);
        System.out.printf("[Pay] end success=%s tx=%s%n", receipt.success(), receipt.transactionId());
        return receipt;
    }

    @Override public PaymentType supportedType() { return delegate.supportedType(); }
}
