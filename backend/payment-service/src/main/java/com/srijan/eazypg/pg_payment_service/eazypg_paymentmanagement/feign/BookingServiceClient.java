package com.srijan.eazypg.pg_payment_service.eazypg_paymentmanagement.feign;

import com.srijan.eazypg.pg_payment_service.eazypg_paymentmanagement.dto.BookingResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient("eazypg-BOOKINGMANAGEMENT")
public interface BookingServiceClient {

    @GetMapping("/api/bookings/{bookingId}")
    BookingResponse getBookingById(@PathVariable("bookingId") Long bookingId);
}

