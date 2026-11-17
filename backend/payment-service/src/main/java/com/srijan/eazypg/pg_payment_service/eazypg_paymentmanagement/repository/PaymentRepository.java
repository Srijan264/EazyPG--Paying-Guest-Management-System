package com.srijan.eazypg.pg_payment_service.eazypg_paymentmanagement.repository;

import com.srijan.eazypg.pg_payment_service.eazypg_paymentmanagement.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {
    List<Payment> findByTenantId(Long tenantId);
    List<Payment> findByOwnerId(Long ownerId);
}
