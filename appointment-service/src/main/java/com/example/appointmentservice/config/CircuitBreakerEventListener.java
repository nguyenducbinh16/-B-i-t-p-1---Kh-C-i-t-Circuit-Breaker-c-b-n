package com.example.appointmentservice.config;

import io.github.resilience4j.circuitbreaker.CircuitBreaker;
import io.github.resilience4j.circuitbreaker.CircuitBreakerRegistry;
import jakarta.annotation.PostConstruct;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CircuitBreakerEventListener {

    private final CircuitBreakerRegistry circuitBreakerRegistry;

    public CircuitBreakerEventListener(CircuitBreakerRegistry circuitBreakerRegistry) {
        this.circuitBreakerRegistry = circuitBreakerRegistry;
    }

    @PostConstruct
    public void registerListeners() {
        CircuitBreaker circuitBreaker = circuitBreakerRegistry
                .circuitBreaker("doctorServiceCB");

        circuitBreaker.getEventPublisher()
                .onStateTransition(event -> {
                    System.out.println("========================================");
                    System.out.println("🔁 CIRCUIT BREAKER STATE CHANGED");
                    System.out.println("Instance: " + event.getCircuitBreakerName());
                    System.out.println("From: " + event.getStateTransition().getFromState());
                    System.out.println("To: " + event.getStateTransition().getToState());
                    System.out.println("========================================");
                })
                .onSuccess(event -> {
                    System.out.println("✅ Request successful");
                })
                .onError(event -> {
                    System.err.println("❌ Request failed: " + event.getThrowable().getMessage());
                });
    }
}