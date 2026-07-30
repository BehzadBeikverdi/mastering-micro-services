package com.stringwavetech.ecommerce.model.request;

import com.stringwavetech.ecommerce.enums.PaymentMethodEnum;
import com.stringwavetech.ecommerce.model.CustomerModel;

import java.math.BigDecimal;

public record PaymentRequestModel(

        BigDecimal amount,
        PaymentMethodEnum paymentMethod,
        Integer orderId,
        String orderReference,
        CustomerModel customer
) {
}
