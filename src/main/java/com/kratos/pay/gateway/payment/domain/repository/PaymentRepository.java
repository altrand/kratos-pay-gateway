package com.kratos.pay.gateway.payment.domain.repository;

import com.kratos.pay.gateway.payment.domain.Payment;

import java.util.Optional;
import java.util.Set;

public interface PaymentRepository {
    void add(Payment payment);
    Optional<Payment> ofId(String id);
    void update(Payment payment);

}
