package com.stringwavetech.ecommerce.repository;

import com.stringwavetech.ecommerce.entity.PaymentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface PaymentRepository extends JpaRepository<PaymentEntity, UUID> {
}
