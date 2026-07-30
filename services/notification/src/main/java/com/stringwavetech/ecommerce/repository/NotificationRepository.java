package com.stringwavetech.ecommerce.repository;


import com.stringwavetech.ecommerce.document.NotificationDocument;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface NotificationRepository extends MongoRepository<NotificationDocument, String> {
}