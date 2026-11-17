package com.srijan.eazypg.pg_payment_service.eazypg_paymentmanagement.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class RazorpayOrderResponse {
    private String orderId;
    private String key;
    private BigDecimal amount;
}
