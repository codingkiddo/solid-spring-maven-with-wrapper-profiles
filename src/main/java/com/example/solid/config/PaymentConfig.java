package com.example.solid.config;

import com.example.solid.adapters.*;
import com.example.solid.domain.PaymentType;
import com.example.solid.ports.FraudChecker;
import com.example.solid.ports.PaymentProcessor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.EnumMap;

@Configuration
public class PaymentConfig {

    @Bean("cardBase")
    public PaymentProcessor cardBase(FraudChecker fraud) { return new CardPaymentProcessor(fraud); }

    @Bean("upiBase")
    public PaymentProcessor upiBase() { return new UpiPaymentProcessor(); }

    @Bean("card")
    public PaymentProcessor cardLogging(PaymentProcessor cardBase) { return new LoggingPaymentProcessor(cardBase); }

    @Bean("upi")
    public PaymentProcessor upiLogging(PaymentProcessor upiBase) { return new LoggingPaymentProcessor(upiBase); }

    @Bean
    public EnumMap<PaymentType, PaymentProcessor> paymentProcessors(PaymentProcessor card,
                                                                    PaymentProcessor upi) {
        var map = new EnumMap<PaymentType, PaymentProcessor>(PaymentType.class);
        map.put(card.supportedType(), card);
        map.put(upi.supportedType(), upi);
        return map;
    }
}
