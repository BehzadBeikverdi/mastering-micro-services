package com.stringwavetech.ecommerce.kafka.order;

import com.stringwavetech.ecommerce.kafka.payment.PaymentMethodEnum;

import java.math.BigDecimal;
import java.util.List;

public record OrderConfirmationModel(

        String orderReference,
        BigDecimal totalAmount,
        PaymentMethodEnum paymentMethod,
        CustomerModel customer,
        List<ProductModel> products
) {
}
