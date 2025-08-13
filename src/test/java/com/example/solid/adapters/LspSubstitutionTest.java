package com.example.solid.adapters;

import com.example.solid.domain.*;
import com.example.solid.ports.PaymentProcessor;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

class LspSubstitutionTest {
    static class FakeProcessor implements PaymentProcessor {
        @Override public PaymentReceipt charge(PaymentRequest req) { return new PaymentReceipt(true, "FAKE-1", "ok"); }
        @Override public PaymentType supportedType() { return PaymentType.UPI; }
    }

    @Test
    void loggingDecorator_behavesLikeDelegate() {
        PaymentProcessor delegate = new FakeProcessor();
        PaymentProcessor decorated = new LoggingPaymentProcessor(delegate);
        var req = new PaymentRequest(PaymentType.UPI, 123, "INR");
        var r1 = delegate.charge(req);
        var r2 = decorated.charge(req);
        assertThat(r2).usingRecursiveComparison().isEqualTo(r1);
        assertThat(decorated.supportedType()).isEqualTo(delegate.supportedType());
    }
}
