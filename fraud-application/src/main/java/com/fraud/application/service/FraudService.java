package com.fraud.application.service;

import com.fraud.application.repository.FraudRepository;
import com.fraud.domain.entities.Fraud;
import com.fraud.domain.response.FraudResponse;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class FraudService {

    private final FraudRepository fraudRepository;

    public FraudService(FraudRepository fraudRepository) {
        this.fraudRepository = fraudRepository;
    }

    public Optional<FraudResponse> getFraudByCustomerId(Long customerId) {
        return fraudRepository.findByCustomerId(customerId)
                .map(this::toResponse);
    }

    private FraudResponse toResponse(Fraud fraud) {
        FraudResponse response = new FraudResponse();

        response.setCustomerId(fraud.getCustomerId());
        response.setIsFraudster(fraud.getIsFraudster());
        response.setCreatedDate(fraud.getCreatedDate());
        response.setLastModifiedDate(fraud.getLastModifiedDate());

        return response;
    }
}
