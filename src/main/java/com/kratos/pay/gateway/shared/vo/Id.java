package com.kratos.pay.gateway.shared.vo;

import java.util.UUID;

public record Id(String value) {

    public Id {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Id cannot be null or empty");
        }
    }

    public static Id generatedId() {
        return new Id(UUID.randomUUID().toString());
    }

    public static Id from(String value) {
        return new Id(value);
    }

    public String value() {
        return value;
    }
}
