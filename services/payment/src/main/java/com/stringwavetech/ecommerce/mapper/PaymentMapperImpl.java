package com.stringwavetech.ecommerce.mapper;

import com.stringwavetech.ecommerce.entity.PaymentEntity;
import com.stringwavetech.ecommerce.model.request.PaymentRequestModel;
import org.springframework.stereotype.Service;

@Service
public class PaymentMapperImpl implements PaymentMapper {

    @Override
    public PaymentEntity toPayment(PaymentRequestModel request) {

        if (request == null) {
            return null;
        }

        return PaymentEntity.builder()
                .paymentMethod(request.paymentMethod())
                .amount(request.amount())
                .orderId(request.orderId())
                .build();
    }
}
