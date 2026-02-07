package com.payment.system.processing.controller;

import com.payment.system.processing.dto.ProductRequest;
import com.payment.system.processing.entity.PaymentOrder;
import com.payment.system.processing.repository.PaymentOrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/processing")
@CrossOrigin(origins = "http://localhost:5173")
public class PaymentProcessingController {

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private PaymentOrderRepository paymentOrderRepository; // Database Agent

    @PostMapping("/buy")
    public PaymentOrder initiatePayment(@RequestBody ProductRequest request) {
        // 1. Save Order to Database (LINK_GENERATED)
        PaymentOrder order = new PaymentOrder();
        order.setProductName(request.getName());
        order.setAmount(request.getAmount());
        order.setQuantity(request.getQuantity());
        order.setCurrency(request.getCurrency());
        order.setStatus("LINK_GENERATED");

        PaymentOrder savedOrder = paymentOrderRepository.save(order);

        // 2. Call Stripe Service
        // Yahan hum Saved Order ki ID bhej rahe hain
        request.setOrderId(savedOrder.getId()); // <--- YE LINE ADD KARNI HAI

        String paymentUrl = restTemplate.postForObject(
                "http://localhost:8080/api/v1/stripe/checkout",
                request,
                String.class
        );

        savedOrder.setPaymentUrl(paymentUrl);
        return paymentOrderRepository.save(savedOrder);
    }
    // Status update karne ke liye naya rasta
    @PostMapping("/update-status")
    public ResponseEntity<?> updateOrderStatus(@RequestBody Map<String, String> data) {

        // 1. Data se Order ID aur Naya Status nikalo
        Long orderId = Long.parseLong(data.get("orderId"));
        String newStatus = data.get("status"); // e.g., "SUCCESS"

        // 2. Database mein order dhundo
        PaymentOrder order = paymentOrderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found!"));

        // 3. Status update karo
        order.setStatus(newStatus);
        paymentOrderRepository.save(order);

        return ResponseEntity.ok("Order Status Updated to: " + newStatus);
    }
}