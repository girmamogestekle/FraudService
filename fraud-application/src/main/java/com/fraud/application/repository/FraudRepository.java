package com.fraud.application.repository;

import com.fraud.domain.entities.Fraud;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface FraudRepository extends MongoRepository<Fraud, String> {

    Optional<Fraud> findByCustomerId(Long customerId);
}
