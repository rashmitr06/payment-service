package com.hsbc.paymentservice.service.impl;

import com.hsbc.paymentservice.dto.PaymentDto;
import com.hsbc.paymentservice.entity.PaymentEntity;
import com.hsbc.paymentservice.model.PaymentStatus;
import com.hsbc.paymentservice.repository.PaymentRepository;
import com.hsbc.paymentservice.service.PaymentService;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;

    public PaymentServiceImpl(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    @Override
    public PaymentDto createPayment(PaymentDto paymentDto) {
        PaymentEntity entity = toEntity(paymentDto);
        entity.setPaymentReference(generatePaymentReference());
        entity.setPaymentStatus(PaymentStatus.PROCESSING);
        entity.setPaymentDate(OffsetDateTime.now());
        PaymentEntity saved = paymentRepository.save(entity);
        saved.setPaymentStatus(PaymentStatus.PAID);
        saved = paymentRepository.save(saved);
        return toDto(saved);
    }

    @Override
    public PaymentDto findById(Long id) {
        return paymentRepository.findById(id)
                .map(this::toDto)
                .orElseThrow(() -> new IllegalArgumentException("Payment not found for id " + id));
    }

    @Override
    public PaymentDto findByPaymentReference(String paymentReference) {
        return paymentRepository.findByPaymentReference(paymentReference)
                .map(this::toDto)
                .orElseThrow(() -> new IllegalArgumentException("Payment not found for reference " + paymentReference));
    }

    @Override
    public List<PaymentDto> findByClaimNumber(String claimNumber) {
        return paymentRepository.findByClaimNumber(claimNumber).stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<PaymentDto> findAllPayments() {
        return paymentRepository.findAll().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public PaymentDto updatePaymentStatus(Long id, PaymentStatus status) {
        PaymentEntity entity = paymentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Payment not found for id " + id));
        entity.setPaymentStatus(status);
        PaymentEntity saved = paymentRepository.save(entity);
        return toDto(saved);
    }

    private PaymentEntity toEntity(PaymentDto dto) {
        PaymentEntity entity = new PaymentEntity();
        entity.setClaimNumber(dto.getClaimNumber());
        entity.setAmount(dto.getAmount());
        entity.setRemarks(dto.getRemarks());
        entity.setPaymentStatus(dto.getPaymentStatus() == null ? PaymentStatus.INITIATED : dto.getPaymentStatus());
        return entity;
    }

    private PaymentDto toDto(PaymentEntity entity) {
        PaymentDto dto = new PaymentDto();
        dto.setId(entity.getId());
        dto.setPaymentReference(entity.getPaymentReference());
        dto.setClaimNumber(entity.getClaimNumber());
        dto.setAmount(entity.getAmount());
        dto.setPaymentStatus(entity.getPaymentStatus());
        dto.setPaymentDate(entity.getPaymentDate());
        dto.setRemarks(entity.getRemarks());
        dto.setCreatedAt(entity.getCreatedAt());
        dto.setUpdatedAt(entity.getUpdatedAt());
        return dto;
    }

    private String generatePaymentReference() {
        return "PAY-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
}
