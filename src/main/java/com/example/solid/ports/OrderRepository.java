package com.example.solid.ports;

import com.example.solid.domain.Order;
import com.example.solid.domain.PaymentReceipt;

public interface OrderRepository {
    void save(Order order, PaymentReceipt receipt);
}
