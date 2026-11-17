package com.srijan.eazypg.pg_booking_service.eazypg_bookingmanagement.dto;

import lombok.Data;

@Data
public class PGDto {
    private Long id;
    private String name;
    private String city;
    private Long ownerId;
}
