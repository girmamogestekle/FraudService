package com.fraud.application;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import java.util.Map;

@SpringBootApplication
public class FraudApplication {
    
    public static void main(String[] args) {
        SpringApplication app = new SpringApplication(FraudApplication.class);
        app.setDefaultProperties(Map.of(
                "spring.application.name", "fraud-application",
                "spring.config.name", "credentials",
                "spring.config.location", "optional:file:./,optional:file:../"));
        app.run(args);
    }
    
}