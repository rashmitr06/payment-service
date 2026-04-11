package com.hsbc.paymentservice.controller;

import com.hsbc.paymentservice.dto.PaymentDto;
import com.hsbc.paymentservice.model.PaymentStatus;
import com.hsbc.paymentservice.service.PaymentService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class PaymentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private PaymentService paymentService;

    @Test
    void processPayment_ShouldReturnPayment() throws Exception {
        PaymentDto response = new PaymentDto();
        response.setId(1L);
        response.setClaimNumber("CLAIM-123");
        response.setAmount(BigDecimal.valueOf(1000.00));
        response.setPaymentStatus(PaymentStatus.PAID);

        when(paymentService.createPayment(any(PaymentDto.class))).thenReturn(response);

        mockMvc.perform(post("/api/payments/process")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"claimNumber\":\"CLAIM-123\",\"amount\":1000.00,\"paymentStatus\":\"INITIATED\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.claimNumber").value("CLAIM-123"));
    }

    @Test
    void getPayments_ShouldReturnList() throws Exception {
        List<PaymentDto> payments = Arrays.asList(new PaymentDto());
        when(paymentService.findAllPayments()).thenReturn(payments);

        mockMvc.perform(get("/api/payments"))
                .andExpect(status().isOk());
    }

    @Test
    void getPayment_ShouldReturnPayment() throws Exception {
        PaymentDto payment = new PaymentDto();
        payment.setId(1L);
        when(paymentService.findById(1L)).thenReturn(payment);

        mockMvc.perform(get("/api/payments/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    void getPaymentByReference_ShouldReturnPayment() throws Exception {
        PaymentDto payment = new PaymentDto();
        payment.setPaymentReference("PAY-123");
        when(paymentService.findByPaymentReference("PAY-123")).thenReturn(payment);

        mockMvc.perform(get("/api/payments/reference/PAY-123"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.paymentReference").value("PAY-123"));
    }

    @Test
    void getPaymentsByClaimNumber_ShouldReturnList() throws Exception {
        List<PaymentDto> payments = Arrays.asList(new PaymentDto());
        when(paymentService.findByClaimNumber("CLAIM-123")).thenReturn(payments);

        mockMvc.perform(get("/api/payments/claim/CLAIM-123"))
                .andExpect(status().isOk());
    }

    @Test
    void updatePaymentStatus_ShouldReturnUpdatedPayment() throws Exception {
        PaymentDto updatedPayment = new PaymentDto();
        updatedPayment.setId(1L);
        updatedPayment.setPaymentStatus(PaymentStatus.FAILED);
        when(paymentService.updatePaymentStatus(eq(1L), any(PaymentStatus.class))).thenReturn(updatedPayment);

        mockMvc.perform(patch("/api/payments/1/status")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"status\":\"FAILED\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.paymentStatus").value("FAILED"));
    }
}package com.hsbc.paymentservice.controller;

import com.hsbc.paymentservice.dto.PaymentDto;
import com.hsbc.paymentservice.model.PaymentStatus;
import com.hsbc.paymentservice.service.PaymentService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(PaymentController.class)
class PaymentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private PaymentService paymentService;

    @Test
    void processPayment_ShouldReturnPayment() throws Exception {
        PaymentDto response = new PaymentDto();
        response.setId(1L);
        response.setClaimNumber("CLAIM-123");
        response.setAmount(BigDecimal.valueOf(1000.00));
        response.setPaymentStatus(PaymentStatus.PAID);

        when(paymentService.createPayment(any(PaymentDto.class))).thenReturn(response);

        mockMvc.perform(post("/api/payments/process")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"claimNumber\":\"CLAIM-123\",\"amount\":1000.00,\"paymentStatus\":\"INITIATED\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.claimNumber").value("CLAIM-123"));
    }

    @Test
    void getPayments_ShouldReturnList() throws Exception {
        List<PaymentDto> payments = Arrays.asList(new PaymentDto());
        when(paymentService.findAllPayments()).thenReturn(payments);

        mockMvc.perform(get("/api/payments"))
                .andExpect(status().isOk());
    }

    @Test
    void getPayment_ShouldReturnPayment() throws Exception {
        PaymentDto payment = new PaymentDto();
        payment.setId(1L);
        when(paymentService.findById(1L)).thenReturn(payment);

        mockMvc.perform(get("/api/payments/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    void getPaymentByReference_ShouldReturnPayment() throws Exception {
        PaymentDto payment = new PaymentDto();
        payment.setPaymentReference("PAY-123");
        when(paymentService.findByPaymentReference("PAY-123")).thenReturn(payment);

        mockMvc.perform(get("/api/payments/reference/PAY-123"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.paymentReference").value("PAY-123"));
    }

    @Test
    void getPaymentsByClaimNumber_ShouldReturnList() throws Exception {
        List<PaymentDto> payments = Arrays.asList(new PaymentDto());
        when(paymentService.findByClaimNumber("CLAIM-123")).thenReturn(payments);

        mockMvc.perform(get("/api/payments/claim/CLAIM-123"))
                .andExpect(status().isOk());
    }

    @Test
    void updatePaymentStatus_ShouldReturnUpdatedPayment() throws Exception {
        PaymentDto updatedPayment = new PaymentDto();
        updatedPayment.setId(1L);
        updatedPayment.setPaymentStatus(PaymentStatus.FAILED);
        when(paymentService.updatePaymentStatus(eq(1L), any(PaymentStatus.class))).thenReturn(updatedPayment);

        mockMvc.perform(patch("/api/payments/1/status")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"status\":\"FAILED\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.paymentStatus").value("FAILED"));
    }
}package com.hsbc.paymentservice.controller;

import com.hsbc.paymentservice.dto.PaymentDto;
import com.hsbc.paymentservice.dto.PaymentStatusUpdateRequest;
import com.hsbc.paymentservice.model.PaymentStatus;
import com.hsbc.paymentservice.service.PaymentService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(PaymentController.class)
class PaymentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private PaymentService paymentService;

    @Test
    void processPayment_ShouldReturnPayment() throws Exception {
        PaymentDto request = new PaymentDto();
        request.setClaimNumber("CLAIM-123");
        request.setAmount(BigDecimal.valueOf(1000.00));
        request.setPaymentStatus(PaymentStatus.INITIATED);

        PaymentDto response = new PaymentDto();
        response.setId(1L);
        response.setClaimNumber("CLAIM-123");
        response.setAmount(BigDecimal.valueOf(1000.00));
        response.setPaymentStatus(PaymentStatus.PAID);

        when(paymentService.createPayment(any(PaymentDto.class))).thenReturn(response);

        mockMvc.perform(post("/api/payments/process")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"claimNumber\":\"CLAIM-123\",\"amount\":1000.00,\"paymentStatus\":\"INITIATED\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.claimNumber").value("CLAIM-123"));
    }

    @Test
    void getPayments_ShouldReturnList() throws Exception {
        List<PaymentDto> payments = Arrays.asList(new PaymentDto());
        when(paymentService.findAllPayments()).thenReturn(payments);

        mockMvc.perform(get("/api/payments"))
                .andExpect(status().isOk());
    }

    @Test
    void getPayment_ShouldReturnPayment() throws Exception {
        PaymentDto payment = new PaymentDto();
        payment.setId(1L);
        when(paymentService.findById(1L)).thenReturn(payment);

        mockMvc.perform(get("/api/payments/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    void getPaymentByReference_ShouldReturnPayment() throws Exception {
        PaymentDto payment = new PaymentDto();
        payment.setPaymentReference("PAY-123");
        when(paymentService.findByPaymentReference("PAY-123")).thenReturn(payment);

        mockMvc.perform(get("/api/payments/reference/PAY-123"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.paymentReference").value("PAY-123"));
    }

    @Test
    void getPaymentsByClaimNumber_ShouldReturnList() throws Exception {
        List<PaymentDto> payments = Arrays.asList(new PaymentDto());
        when(paymentService.findByClaimNumber("CLAIM-123")).thenReturn(payments);

        mockMvc.perform(get("/api/payments/claim/CLAIM-123"))
                .andExpect(status().isOk());
    }

    @Test
    void updatePaymentStatus_ShouldReturnUpdatedPayment() throws Exception {
        PaymentDto updatedPayment = new PaymentDto();
        updatedPayment.setId(1L);
        updatedPayment.setPaymentStatus(PaymentStatus.FAILED);
        when(paymentService.updatePaymentStatus(eq(1L), any(PaymentStatus.class))).thenReturn(updatedPayment);

        mockMvc.perform(patch("/api/payments/1/status")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"status\":\"FAILED\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.paymentStatus").value("FAILED"));
    }
}package com.hsbc.paymentservice.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.hsbc.paymentservice.dto.PaymentDto;
import com.hsbc.paymentservice.dto.PaymentStatusUpdateRequest;
import com.hsbc.paymentservice.model.PaymentStatus;
import com.hsbc.paymentservice.PaymentServiceApplication;
import com.hsbc.paymentservice.service.PaymentService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest(classes = PaymentServiceApplication.class)
@AutoConfigureMockMvc
class PaymentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private PaymentService paymentService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void processPayment_ShouldReturnCreatedPayment() throws Exception {
        // Given
        PaymentDto request = createPaymentDto();
        PaymentDto response = createPaymentDto();
        response.setId(1L);
        response.setPaymentReference("PAY-12345678");
        response.setPaymentStatus(PaymentStatus.PAID);

        when(paymentService.createPayment(any(PaymentDto.class))).thenReturn(response);

        // When & Then
        mockMvc.perform(post("/api/payments/process")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.paymentReference").value("PAY-12345678"))
                .andExpect(jsonPath("$.paymentStatus").value("PAID"));
    }

    @Test
    void getPayment_ShouldReturnPayment() throws Exception {
        // Given
        PaymentDto payment = createPaymentDto();
        payment.setId(1L);
        when(paymentService.findById(1L)).thenReturn(payment);

        // When & Then
        mockMvc.perform(get("/api/payments/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    void getPaymentByReference_ShouldReturnPayment() throws Exception {
        // Given
        PaymentDto payment = createPaymentDto();
        payment.setId(1L);
        when(paymentService.findByPaymentReference("PAY-12345678")).thenReturn(payment);

        // When & Then
        mockMvc.perform(get("/api/payments/reference/PAY-12345678"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    void getPaymentsByClaimNumber_ShouldReturnPayments() throws Exception {
        // Given
        List<PaymentDto> payments = Arrays.asList(createPaymentDto());
        when(paymentService.findByClaimNumber("CLAIM-123")).thenReturn(payments);

        // When & Then
        mockMvc.perform(get("/api/payments/claim/CLAIM-123"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].claimNumber").value("CLAIM-123"));
    }

    @Test
    void updatePaymentStatus_ShouldReturnUpdatedPayment() throws Exception {
        // Given
        PaymentDto updatedPayment = createPaymentDto();
        updatedPayment.setId(1L);
        updatedPayment.setPaymentStatus(PaymentStatus.FAILED);

        PaymentStatusUpdateRequest request = new PaymentStatusUpdateRequest();
        request.setStatus(PaymentStatus.FAILED);

        when(paymentService.updatePaymentStatus(eq(1L), eq(PaymentStatus.FAILED))).thenReturn(updatedPayment);

        // When & Then
        mockMvc.perform(patch("/api/payments/1/status")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.paymentStatus").value("FAILED"));
    }

    private PaymentDto createPaymentDto() {
        PaymentDto dto = new PaymentDto();
        dto.setClaimNumber("CLAIM-123");
        dto.setAmount(BigDecimal.valueOf(1000.00));
        dto.setPaymentStatus(PaymentStatus.INITIATED);
        dto.setPaymentDate(OffsetDateTime.now());
        dto.setRemarks("Test payment");
        return dto;
    }
}