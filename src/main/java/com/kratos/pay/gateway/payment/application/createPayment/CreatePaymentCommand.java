package com.kratos.pay.gateway.payment.application.createPayment;

public record CreatePaymentCommand (
        String paymentId,
        String paymentChannel,
        String phoneNumber,
        int amount) {}
