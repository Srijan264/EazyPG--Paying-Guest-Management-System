package com.srijan.eazypg.pg_booking_service.eazypg_bookingmanagement.repository;

import com.srijan.eazypg.pg_booking_service.eazypg_bookingmanagement.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByTenantId(Long tenantId);
}
