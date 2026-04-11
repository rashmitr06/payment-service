package com.hsbc.paymentservice.service;

import com.hsbc.paymentservice.dto.PaymentDto;
import com.hsbc.paymentservice.entity.PaymentEntity;
import com.hsbc.paymentservice.model.PaymentStatus;
import com.hsbc.paymentservice.repository.PaymentRepository;
import com.hsbc.paymentservice.service.impl.PaymentServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PaymentServiceTest {

    @Mock
    private PaymentRepository paymentRepository;

    @InjectMocks
    private PaymentServiceImpl paymentService;

    @Test
    void createPayment_ShouldCreateAndReturnPayment() {
        // Given
        PaymentDto request = createPaymentDto();
        PaymentEntity savedEntity = createPaymentEntity();
        savedEntity.setId(1L);
        savedEntity.setPaymentReference("PAY-12345678");
        savedEntity.setPaymentStatus(PaymentStatus.PAID);

        when(paymentRepository.save(any(PaymentEntity.class))).thenReturn(savedEntity);

        // When
        PaymentDto result = paymentService.createPayment(request);

        // Then
        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getPaymentReference()).isEqualTo("PAY-12345678");
        assertThat(result.getPaymentStatus()).isEqualTo(PaymentStatus.PAID);
        assertThat(result.getClaimNumber()).isEqualTo("CLAIM-123");
    }

    @Test
    void findById_ShouldReturnPayment() {
        // Given
        PaymentEntity entity = createPaymentEntity();
        entity.setId(1L);
        when(paymentRepository.findById(1L)).thenReturn(Optional.of(entity));

        // When
        PaymentDto result = paymentService.findById(1L);

        // Then
        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getClaimNumber()).isEqualTo("CLAIM-123");
    }

    @Test
    void findById_ShouldThrowException_WhenPaymentNotFound() {
        // Given
        when(paymentRepository.findById(1L)).thenReturn(Optional.empty());

        // When & Then
        assertThatThrownBy(() -> paymentService.findById(1L))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Payment not found for id 1");
    }

    @Test
    void findByPaymentReference_ShouldReturnPayment() {
        // Given
        PaymentEntity entity = createPaymentEntity();
        entity.setId(1L);
        when(paymentRepository.findByPaymentReference("PAY-12345678")).thenReturn(Optional.of(entity));

        // When
        PaymentDto result = paymentService.findByPaymentReference("PAY-12345678");

        // Then
        assertThat(result.getId()).isEqualTo(1L);
    }

    @Test
    void findByClaimNumber_ShouldReturnPayments() {
        // Given
        List<PaymentEntity> entities = Arrays.asList(createPaymentEntity());
        when(paymentRepository.findByClaimNumber("CLAIM-123")).thenReturn(entities);

        // When
        List<PaymentDto> result = paymentService.findByClaimNumber("CLAIM-123");

        // Then
        assertThat(result).hasSize(1);
        assertThat(result.get(0).getClaimNumber()).isEqualTo("CLAIM-123");
    }

    @Test
    void updatePaymentStatus_ShouldUpdateAndReturnPayment() {
        // Given
        PaymentEntity entity = createPaymentEntity();
        entity.setId(1L);
        entity.setPaymentStatus(PaymentStatus.PROCESSING);

        PaymentEntity updatedEntity = createPaymentEntity();
        updatedEntity.setId(1L);
        updatedEntity.setPaymentStatus(PaymentStatus.FAILED);

        when(paymentRepository.findById(1L)).thenReturn(Optional.of(entity));
        when(paymentRepository.save(any(PaymentEntity.class))).thenReturn(updatedEntity);

        // When
        PaymentDto result = paymentService.updatePaymentStatus(1L, PaymentStatus.FAILED);

        // Then
        assertThat(result.getPaymentStatus()).isEqualTo(PaymentStatus.FAILED);
    }

    private PaymentDto createPaymentDto() {
        PaymentDto dto = new PaymentDto();
        dto.setClaimNumber("CLAIM-123");
        dto.setAmount(BigDecimal.valueOf(1000.00));
        dto.setPaymentStatus(PaymentStatus.INITIATED);
        dto.setRemarks("Test payment");
        return dto;
    }

    private PaymentEntity createPaymentEntity() {
        PaymentEntity entity = new PaymentEntity();
        entity.setClaimNumber("CLAIM-123");
        entity.setAmount(BigDecimal.valueOf(1000.00));
        entity.setPaymentStatus(PaymentStatus.INITIATED);
        entity.setPaymentDate(OffsetDateTime.now());
        entity.setRemarks("Test payment");
        entity.setCreatedAt(OffsetDateTime.now());
        entity.setUpdatedAt(OffsetDateTime.now());
        return entity;
    }
}