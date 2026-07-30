package com.stringwavetech.ecommerce.kafka.payment;

import java.math.BigDecimal;

public record PaymentConfirmationModel(

        String orderReference,
        BigDecimal amount,
        PaymentMethodEnum paymentMethod,
        String customerFirstname,
        String customerLastname,
        String customerEmail
) {
}
