package com.payment.system.processing.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "payment_orders")
@Data
public class PaymentOrder {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String productName;
    private Long amount;
    private Long quantity;
    private String currency;

    private String status;

    // SABSE ZAROORI LINE (Dhyaan se check karein)
    @Lob
    @Column(columnDefinition = "TEXT")
    private String paymentUrl;

    private LocalDateTime orderDate;

    @PrePersist
    public void setupDate() {
        this.orderDate = LocalDateTime.now();
    }
}