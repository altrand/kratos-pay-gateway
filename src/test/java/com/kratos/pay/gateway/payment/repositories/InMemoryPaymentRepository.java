package com.kratos.pay.gateway.payment.repositories;

import com.kratos.pay.gateway.payment.domain.Payment;
import com.kratos.pay.gateway.payment.domain.repository.PaymentRepository;

import java.util.HashMap;
import java.util.Optional;
import java.util.Set;

public class InMemoryPaymentRepository implements PaymentRepository {
    public HashMap<String, Payment> payments = new HashMap<>();

    @Override
    public void add(Payment payment) {
        this.payments.put(payment.id(), payment);
    }

    @Override
    public Optional<Payment> ofId(String id) {
        return Optional.ofNullable(payments.get(id));
    }

    @Override
    public void update(Payment payment) {
        this.payments.put(payment.id(), payment);
    }

}
