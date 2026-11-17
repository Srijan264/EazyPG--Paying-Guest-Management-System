package com.srijan.eazypg.pg_payment_service.eazypg_paymentmanagement.dto;

import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
public class RazorpayOrderRequest {
    private Long bookingId;
    private Double amount;
}
