package com.stringwavetech.ecommerce.document;

import com.stringwavetech.ecommerce.enums.NotificationTypeEnum;
import com.stringwavetech.ecommerce.kafka.order.OrderConfirmationModel;
import com.stringwavetech.ecommerce.kafka.payment.PaymentConfirmationModel;
import lombok.*;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = BaseDocument.PREFIX + "notifications")
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class NotificationDocument extends BaseDocument {

    private NotificationTypeEnum type;
    private LocalDateTime notificationDate;
    private OrderConfirmationModel orderConfirmation;
    private PaymentConfirmationModel paymentConfirmation;
}
