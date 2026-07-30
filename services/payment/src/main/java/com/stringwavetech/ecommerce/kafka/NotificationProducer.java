package com.stringwavetech.ecommerce.kafka;

import com.stringwavetech.ecommerce.model.PaymentNotification;

public interface NotificationProducer {

    void sendNotification(PaymentNotification request);
}
