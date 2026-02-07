package com.payment.system.processing.repository;

import com.payment.system.processing.entity.PaymentOrder;
import org.springframework.data.jpa.repository.JpaRepository;

// JpaRepository<EntityName, ID_Type>
public interface PaymentOrderRepository extends JpaRepository<PaymentOrder, Long> {
    //  Spring Boot baaki saare methods (save, find, delete) khud banayga .
}