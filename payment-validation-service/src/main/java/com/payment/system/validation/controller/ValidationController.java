package com.payment.system.validation.controller;

import com.payment.system.validation.dto.ProductRequest;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/validation")
public class ValidationController {

    @PostMapping("/check")
    public ResponseEntity<?> validateRequest(@Valid @RequestBody ProductRequest request, BindingResult result) {


        if (result.hasErrors()) {
            Map<String, String> errors = new HashMap<>();

            // Har error ko collect karo
            for (FieldError error : result.getFieldErrors()) {
                errors.put(error.getField(), error.getDefaultMessage());
            }

            return ResponseEntity.badRequest().body(errors);
        }


        return ResponseEntity.ok("Request is Valid! ✅");
    }
}