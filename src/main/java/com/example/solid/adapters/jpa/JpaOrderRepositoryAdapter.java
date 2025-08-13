package com.example.solid.adapters.jpa;

import com.example.solid.domain.Order;
import com.example.solid.domain.PaymentReceipt;
import com.example.solid.ports.OrderRepository;
import org.springframework.stereotype.Repository;

@Repository
public class JpaOrderRepositoryAdapter implements OrderRepository {
    private final OrderPaymentJpaRepository jpa;

    public JpaOrderRepositoryAdapter(OrderPaymentJpaRepository jpa) {
        this.jpa = jpa;
    }

    @Override
    public void save(Order order, PaymentReceipt receipt) {
        OrderPaymentEntity e = new OrderPaymentEntity();
        e.setOrderId(order.id());
        e.setCustomerEmail(order.customerEmail());
        e.setCustomerPhone(order.customerPhone());
        e.setDescription(order.description());
        e.setTransactionId(receipt.transactionId());
        e.setSuccess(receipt.success());
        e.setMessage(receipt.message());
        // amount/currency/type are filled by controller payload mapping
        jpa.save(e);
    }
}
