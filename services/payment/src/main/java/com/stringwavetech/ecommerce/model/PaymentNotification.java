package com.stringwavetech.ecommerce.model;

import com.stringwavetech.ecommerce.enums.PaymentMethodEnum;

import java.math.BigDecimal;

public record PaymentNotification(

        String orderReference,
        BigDecimal amount,
        PaymentMethodEnum paymentMethod,
        String customerFirstname,
        String customerLastname,
        String customerEmail
) {
}
