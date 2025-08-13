package com.example.solid.app;

import com.example.solid.adapters.LoggingPaymentProcessor;
import com.example.solid.adapters.CardPaymentProcessor;
import com.example.solid.domain.*;
import com.example.solid.ports.*;
import org.junit.jupiter.api.Test;
import java.util.EnumMap;
import static org.mockito.Mockito.*;
import static org.assertj.core.api.Assertions.assertThat;

class OrderServiceCardTest {
    @Test
    void process_withCard_callsRepoAndNotifiers() {
        OrderRepository repo = mock(OrderRepository.class);
        EmailSender email = mock(EmailSender.class);
        SmsSender sms = mock(SmsSender.class);

        PaymentProcessor card = new LoggingPaymentProcessor(new CardPaymentProcessor(req -> {
            if (req.amountInPaise() <= 0) throw new IllegalArgumentException();
        }));

        EnumMap<PaymentType, PaymentProcessor> map = new EnumMap<>(PaymentType.class);
        map.put(card.supportedType(), card);

        var service = new OrderService(map, repo, email, sms);

        var order = new Order("O1", "a@b.com", "+910000000000", "Thing");
        var req = new PaymentRequest(PaymentType.CARD, 1000, "INR");

        var receipt = service.process(order, req);

        assertThat(receipt.success()).isTrue();
        verify(repo).save(eq(order), any());
        verify(email).sendEmail(eq("a@b.com"), contains("O1"), any());
        verify(sms).sendSms(eq("+910000000000"), contains("Tx="));
    }
}
