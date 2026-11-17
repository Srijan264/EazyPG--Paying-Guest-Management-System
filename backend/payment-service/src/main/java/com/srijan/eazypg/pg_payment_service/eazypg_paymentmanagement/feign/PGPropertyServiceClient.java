package com.srijan.eazypg.pg_payment_service.eazypg_paymentmanagement.feign;


import com.srijan.eazypg.pg_payment_service.eazypg_paymentmanagement.config.FeignClientConfig;
import com.srijan.eazypg.pg_payment_service.eazypg_paymentmanagement.dto.PGResponseDto;
import com.srijan.eazypg.pg_payment_service.eazypg_paymentmanagement.exception.ResourceNotFoundException;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "eazypg-PROPERTY-SERVICE", configuration = FeignClientConfig.class)
public interface PGPropertyServiceClient {


    @PreAuthorize("hasAnyRole('OWNER','TENANT','ADMIN')")
    @GetMapping("/api/pgs/{id}")
    public ResponseEntity<PGResponseDto> getById(@PathVariable Long id);
}
