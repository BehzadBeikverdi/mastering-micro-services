package com.stringwavetech.ecommerce.mapper;

import com.stringwavetech.ecommerce.entity.PaymentEntity;
import com.stringwavetech.ecommerce.model.request.PaymentRequestModel;

public interface PaymentMapper {

    PaymentEntity toPayment(PaymentRequestModel request);
}
