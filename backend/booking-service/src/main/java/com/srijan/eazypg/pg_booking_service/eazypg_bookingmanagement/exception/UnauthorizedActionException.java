package com.srijan.eazypg.pg_booking_service.eazypg_bookingmanagement.exception;

public class UnauthorizedActionException extends RuntimeException {
    public UnauthorizedActionException(String message) {
        super(message);
    }
}
