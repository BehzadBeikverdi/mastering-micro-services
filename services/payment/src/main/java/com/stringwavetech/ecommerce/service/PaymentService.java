package com.stringwavetech.ecommerce.service;

import com.stringwavetech.ecommerce.model.BaseResponseModel;
import com.stringwavetech.ecommerce.model.request.PaymentRequestModel;
import jakarta.validation.Valid;

public interface PaymentService {

    BaseResponseModel<String> createPayment(@Valid PaymentRequestModel request);
}
