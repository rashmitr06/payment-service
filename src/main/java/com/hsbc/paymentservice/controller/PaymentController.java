package com.hsbc.paymentservice.controller;

import com.hsbc.paymentservice.dto.PaymentDto;
import com.hsbc.paymentservice.dto.PaymentStatusUpdateRequest;
import com.hsbc.paymentservice.service.PaymentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/payments")
@Tag(name = "Payments", description = "Payment processing APIs")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping("/process")
    @Operation(summary = "Process a payment for an approved claim")
    public ResponseEntity<PaymentDto> processPayment(@RequestBody @Valid PaymentDto paymentDto) {
        return ResponseEntity.ok(paymentService.createPayment(paymentDto));
    }

    @GetMapping
    @Operation(summary = "List all payments")
    public ResponseEntity<List<PaymentDto>> getPayments() {
        return ResponseEntity.ok(paymentService.findAllPayments());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get payment by ID")
    public ResponseEntity<PaymentDto> getPayment(@PathVariable Long id) {
        return ResponseEntity.ok(paymentService.findById(id));
    }

    @GetMapping("/reference/{paymentReference}")
    @Operation(summary = "Get payment by payment reference")
    public ResponseEntity<PaymentDto> getPaymentByReference(@PathVariable String paymentReference) {
        return ResponseEntity.ok(paymentService.findByPaymentReference(paymentReference));
    }

    @GetMapping("/claim/{claimNumber}")
    @Operation(summary = "Get payments for a claim")
    public ResponseEntity<List<PaymentDto>> getPaymentsByClaimNumber(@PathVariable String claimNumber) {
        return ResponseEntity.ok(paymentService.findByClaimNumber(claimNumber));
    }

    @PatchMapping("/{id}/status")
    @Operation(summary = "Update payment status")
    public ResponseEntity<PaymentDto> updatePaymentStatus(@PathVariable Long id, @RequestBody @Valid PaymentStatusUpdateRequest request) {
        return ResponseEntity.ok(paymentService.updatePaymentStatus(id, request.getStatus()));
    }
}
