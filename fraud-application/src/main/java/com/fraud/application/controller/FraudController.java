package com.fraud.application.controller;

import com.fraud.application.service.FraudService;
import com.fraud.domain.response.FraudResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/frauds")
public class FraudController {

    private final FraudService fraudService;

    public FraudController(FraudService fraudService) {
        this.fraudService = fraudService;
    }

    @GetMapping("/{customerId}")
    public ResponseEntity<FraudResponse> getFraudByCustomerId(
            @PathVariable("customerId") Long customerId) {

        return ResponseEntity.of(
                fraudService.getFraudByCustomerId(customerId));
    }
}
