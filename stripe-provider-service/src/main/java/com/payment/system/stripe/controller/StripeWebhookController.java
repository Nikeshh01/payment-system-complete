package com.payment.system.stripe.controller;

import com.stripe.model.Event;
import com.stripe.model.checkout.Session;
import com.stripe.net.Webhook;
import org.slf4j.Logger;             // <--- PDF Requirement
import org.slf4j.LoggerFactory;      // <--- PDF Requirement
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/stripe")
public class StripeWebhookController {

    // 1. Logger Object बनाना (PDF Page 13 Rule)
    private static final Logger logger = LoggerFactory.getLogger(StripeWebhookController.class);

    @Value("${stripe.webhook.secret}")
    private String endpointSecret;

    private final RestTemplate restTemplate = new RestTemplate();

    @PostMapping("/webhook")
    public String handleStripeEvent(@RequestBody String payload, @RequestHeader("Stripe-Signature") String sigHeader) {
        Event event;

        try {
            event = Webhook.constructEvent(payload, sigHeader, endpointSecret);
        } catch (Exception e) {
            // Error Logging
            logger.error("❌ Webhook Error: {}", e.getMessage());
            return "Webhook Error: " + e.getMessage();
        }

        if ("checkout.session.completed".equals(event.getType())) {
            Session session = (Session) event.getDataObjectDeserializer().getObject().orElse(null);

            if (session != null) {
                String orderId = session.getMetadata().get("orderId");

                // Info Logging (Instead of System.out.println)
                logger.info("✅ Payment Success detected for Order ID: {}", orderId);

                updateOrderInDatabase(orderId);
            }
        }
        return "Received";
    }

    private void updateOrderInDatabase(String orderId) {
        String url = "http://localhost:8082/api/v1/processing/update-status";
        Map<String, String> request = new HashMap<>();
        request.put("orderId", orderId);
        request.put("status", "SUCCESS");

        try {
            restTemplate.postForEntity(url, request, String.class);
            logger.info("🚀 Database updated successfully via API call.");
        } catch (Exception e) {
            logger.error("❌ Failed to update Database: {}", e.getMessage());
        }
    }
}