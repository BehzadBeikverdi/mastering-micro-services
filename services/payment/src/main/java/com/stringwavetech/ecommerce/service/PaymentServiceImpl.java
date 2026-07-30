package com.stringwavetech.ecommerce.service;

import com.stringwavetech.ecommerce.kafka.NotificationProducer;
import com.stringwavetech.ecommerce.mapper.PaymentMapper;
import com.stringwavetech.ecommerce.model.BaseResponseModel;
import com.stringwavetech.ecommerce.model.PaymentNotification;
import com.stringwavetech.ecommerce.model.request.PaymentRequestModel;
import com.stringwavetech.ecommerce.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository repository;
    private final PaymentMapper mapper;
    private final NotificationProducer notificationProducer;

    @Override
     public BaseResponseModel<String> createPayment(PaymentRequestModel request) {

        var payment = repository.save(mapper.toPayment(request));
        this.notificationProducer.sendNotification(
                new PaymentNotification(
                        request.orderReference(),
                        request.amount(),
                        request.paymentMethod(),
                        request.customer().firstname(),
                        request.customer().lastname(),
                        request.customer().email()
                )
        );
        return BaseResponseModel.success("Action Successfully", null);
    }
}
