package com.example.solid.app;

import com.example.solid.domain.*;
import com.example.solid.ports.*;
import org.springframework.stereotype.Service;

import java.util.EnumMap;

@Service
public class OrderService {
    private final EnumMap<PaymentType, PaymentProcessor> processors;
    private final OrderRepository repo;
    private final EmailSender email;
    private final SmsSender sms;

    public OrderService(EnumMap<PaymentType, PaymentProcessor> processors,
                        OrderRepository repo,
                        EmailSender email,
                        SmsSender sms) {
        this.processors = processors; this.repo = repo; this.email = email; this.sms = sms;
    }

    public PaymentReceipt process(Order order, PaymentRequest req) {
        var processor = processors.get(req.type());
        if (processor == null) throw new IllegalArgumentException("No processor for " + req.type());
        var receipt = processor.charge(req);
        repo.save(order, receipt);
        email.sendEmail(order.customerEmail(), "Order " + order.id() + " paid",
                "Thanks! " + receipt.message() + " / tx=" + receipt.transactionId());
        sms.sendSms(order.customerPhone(), "Payment success. Tx=" + receipt.transactionId());
        return receipt;
    }
}
