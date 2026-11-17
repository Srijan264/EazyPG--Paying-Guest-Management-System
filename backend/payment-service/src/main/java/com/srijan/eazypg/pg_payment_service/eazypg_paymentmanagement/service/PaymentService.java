package com.srijan.eazypg.pg_payment_service.eazypg_paymentmanagement.service;

import com.srijan.eazypg.pg_payment_service.eazypg_paymentmanagement.dto.CreatePaymentRequest;
import com.srijan.eazypg.pg_payment_service.eazypg_paymentmanagement.dto.PaymentResponse;

import java.util.List;

public interface PaymentService {
    PaymentResponse createPayment(CreatePaymentRequest request, Long tenantId);
    PaymentResponse getPaymentById(Long id);
    List<PaymentResponse> getPaymentsByTenant(Long tenantId);
    List<PaymentResponse> getPaymentsByOwner(Long ownerId);
}
