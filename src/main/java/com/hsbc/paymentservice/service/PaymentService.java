package com.hsbc.paymentservice.service;

import com.hsbc.paymentservice.dto.PaymentDto;
import com.hsbc.paymentservice.model.PaymentStatus;
import java.util.List;

public interface PaymentService {
    PaymentDto createPayment(PaymentDto paymentDto);
    PaymentDto findById(Long id);
    PaymentDto findByPaymentReference(String paymentReference);
    List<PaymentDto> findByClaimNumber(String claimNumber);
    List<PaymentDto> findAllPayments();
    PaymentDto updatePaymentStatus(Long id, PaymentStatus status);
}
