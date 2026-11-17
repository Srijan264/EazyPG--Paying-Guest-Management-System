package com.srijan.eazypg.pg_booking_service.eazypg_bookingmanagement.client;

import com.srijan.eazypg.pg_booking_service.eazypg_bookingmanagement.config.FeignClientConfig;
import com.srijan.eazypg.pg_booking_service.eazypg_bookingmanagement.dto.PGDto;
import com.srijan.eazypg.pg_booking_service.eazypg_bookingmanagement.dto.PGResponseDto;
import com.srijan.eazypg.pg_booking_service.eazypg_bookingmanagement.dto.RoomDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "eazypg-property-service", configuration = FeignClientConfig.class)
public interface PGPropertyClient {

    @PreAuthorize("hasAnyRole('OWNER','TENANT')")
    @GetMapping("api/pgs/{id}")
    public ResponseEntity<PGResponseDto> getById(@PathVariable Long id);
}

