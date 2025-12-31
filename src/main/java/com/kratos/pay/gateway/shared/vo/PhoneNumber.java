package com.kratos.pay.gateway.shared.vo;

public record PhoneNumber(String value) {

    /*public PhoneNumber(String value) {
        if (value == null || !value.matches("^(65|67|68|69)\\d{6}$")) {
            throw new IllegalArgumentException("Invalid mobile money phone number");
        }
        this.value = value;
    }*/

    public String value() {
        return value;
    }
}
