package com.kratos.pay.gateway.payment.domain;

import com.kratos.pay.gateway.payment.domain.enums.PaymentChannel;
import com.kratos.pay.gateway.payment.domain.enums.PaymentStatus;
import com.kratos.pay.gateway.payment.domain.snapshot.PaymentSnapshot;
import com.kratos.pay.gateway.payment.domain.vo.Money;
import com.kratos.pay.gateway.shared.vo.Id;
import com.kratos.pay.gateway.shared.vo.PhoneNumber;

public class Payment {
    private Id id;
    private Money amount;
    private PhoneNumber phoneNumber;
    private PaymentChannel paymentChannel;
    private PaymentStatus paymentStatus;

    public static Payment Create(
            Id paymentId,
            PaymentChannel paymentChannel,
            PhoneNumber phoneNumber,
            Money amount
    ) {
        return new Payment(paymentId, paymentChannel, phoneNumber, amount );
    }

    private Payment(Id paymentId, PaymentChannel paymentChannel,PhoneNumber phoneNumber, Money amount) {
        this.id = paymentId;
        this.phoneNumber = phoneNumber;
        this.amount = amount;
        this.paymentChannel = paymentChannel;


    }

    public PaymentSnapshot snapshot() {
        return new PaymentSnapshot(
                id.value(),
                paymentChannel.code(),
                phoneNumber.value(),
                amount.value());
    }

    public String id() {
        return id.value();
    }

}
