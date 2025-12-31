package com.kratos.pay.gateway.payment.domain.vo;

import java.math.BigDecimal;

public record Money(int amount) {

    public Money(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        this.amount = amount;
    }

    public int value() {
        return amount;
    }

}
