package com.srijan.eazypg.pg_booking_service.eazypg_bookingmanagement.service;

import com.srijan.eazypg.pg_booking_service.eazypg_bookingmanagement.dto.BookingResponse;
import com.srijan.eazypg.pg_booking_service.eazypg_bookingmanagement.dto.CreateBookingRequest;
import com.srijan.eazypg.pg_booking_service.eazypg_bookingmanagement.entity.Booking;

import java.util.List;

public interface BookingService {
    BookingResponse createBooking(CreateBookingRequest request, Long tenantId);
    void cancelBooking(Long bookingId, Long tenantId);
    List<BookingResponse> getBookingsByTenant(Long tenantId);

    BookingResponse getBookingById(Long bookingId);
}
