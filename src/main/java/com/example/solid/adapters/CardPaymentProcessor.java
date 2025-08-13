package com.example.solid.adapters;

import com.example.solid.domain.PaymentReceipt;
import com.example.solid.domain.PaymentRequest;
import com.example.solid.domain.PaymentType;
import com.example.solid.ports.FraudChecker;
import com.example.solid.ports.PaymentProcessor;

public class CardPaymentProcessor implements PaymentProcessor {
    private final FraudChecker fraud;
    public CardPaymentProcessor(FraudChecker fraud) { this.fraud = fraud; }

    @Override public PaymentReceipt charge(PaymentRequest req) {
        fraud.check(req);
        return new PaymentReceipt(true, "CARD-" + System.nanoTime(), "Charged via card");
    }
    @Override public PaymentType supportedType() { return PaymentType.CARD; }
}
