package com.srijan.eazypg.pg_booking_service.eazypg_bookingmanagement.client;

import com.srijan.eazypg.pg_booking_service.eazypg_bookingmanagement.config.FeignClientConfig;
import com.srijan.eazypg.pg_booking_service.eazypg_bookingmanagement.dto.RoomDto;
import com.srijan.eazypg.pg_booking_service.eazypg_bookingmanagement.dto.RoomResponseDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@FeignClient("eazypg-PROPERTY-SERVICE")
public interface RoomClient {
    @PreAuthorize("hasAnyRole('OWNER','TENANT')")
    @GetMapping("api/pgs/{pgId}/rooms/{roomId}")
    public ResponseEntity<RoomResponseDto> getRoomByPgAndRoomId(
            @PathVariable Long pgId,
            @PathVariable Long roomId);


    @PutMapping("/api/pgs/{pgId}/rooms/{roomId}/availability")
    void updateRoomAvailability(
                @PathVariable("pgId") Long pgId,
                @PathVariable("roomId") Long roomId,
                @RequestParam("available") boolean available
    );

}
