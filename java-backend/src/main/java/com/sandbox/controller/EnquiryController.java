package com.sandbox.controller;

import com.sandbox.dto.EnquiryRequest;
import com.sandbox.model.Enquiry;
import com.sandbox.service.EnquiryService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class EnquiryController {

    private final EnquiryService enquiryService;

    public EnquiryController(EnquiryService enquiryService) {
        this.enquiryService = enquiryService;
    }

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of("status", "UP", "service", "SandBox Skill Institute API");
    }

    @PostMapping("/enquiries")
    public ResponseEntity<Map<String, Object>> submit(@Valid @RequestBody EnquiryRequest request) {
        Enquiry saved = enquiryService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
                "success", true,
                "enquiryId", saved.getId(),
                "message", "Thank you! Your enquiry has been received. Our team will contact you soon."
        ));
    }
}
