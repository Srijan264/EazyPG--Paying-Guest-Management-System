package com.srijan.eazypg.pg_payment_service.eazypg_paymentmanagement.dto;

import com.srijan.eazypg.pg_payment_service.eazypg_paymentmanagement.enums.PaymentMethodEnum;
import com.srijan.eazypg.pg_payment_service.eazypg_paymentmanagement.enums.PaymentStatusEnum;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class PaymentResponse {

    private Long id;
    private Long bookingId;
    private Long tenantId;
    private Long ownerId;
    private Double amount;
    private PaymentMethodEnum paymentMethod;
    private PaymentStatusEnum status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
