package com.hsbc.paymentservice.service;

import com.hsbc.paymentservice.dto.PaymentDto;
import java.util.List;

public interface PaymentService {
    PaymentDto createPayment(PaymentDto paymentDto);
    PaymentDto findById(Long id);
    List<PaymentDto> findByClaimNumber(String claimNumber);
    List<PaymentDto> findAllPayments();
}
