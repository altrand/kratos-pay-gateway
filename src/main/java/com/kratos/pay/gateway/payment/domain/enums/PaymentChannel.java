package com.kratos.pay.gateway.payment.domain.enums;

public enum PaymentChannel {

    MTN_MOBILE_MONEY("01"),
    ORANGE_MONEY("02");

    private final String code;

    PaymentChannel(String code) {
        this.code = code;
    }

    public String code() {
        return code;
    }

    public static PaymentChannel fromCode(String code) {
        for (PaymentChannel channel : values()) {
            if (channel.code.equals(code)) {
                return channel;
            }
        }
        throw new IllegalArgumentException("Unknown PaymentChannel code: " + code);
    }
}

