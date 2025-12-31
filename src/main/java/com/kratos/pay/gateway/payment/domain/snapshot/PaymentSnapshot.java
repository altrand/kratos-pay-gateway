package com.kratos.pay.gateway.payment.domain.snapshot;

public record PaymentSnapshot(
        String id,
        String paymentChannel,
        String phoneNumber,
        int amount) {}
