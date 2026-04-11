package com.hsbc.paymentservice.repository;

import com.hsbc.paymentservice.entity.PaymentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PaymentRepository extends JpaRepository<PaymentEntity, Long> {
    List<PaymentEntity> findByClaimNumber(String claimNumber);
}
