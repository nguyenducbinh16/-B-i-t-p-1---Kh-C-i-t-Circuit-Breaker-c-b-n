package com.example.appointmentservice.service;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.client.ResourceAccessException;

@Service
public class AppointmentService {

    @Autowired
    private RestTemplate restTemplate;

    private static final String DOCTOR_SERVICE_URL = "http://localhost:8082";

    @CircuitBreaker(name = "doctorServiceCB", fallbackMethod = "fallbackGetDoctorSchedule")
    @Retry(name = "doctorServiceCB", fallbackMethod = "fallbackGetDoctorSchedule")
    public String checkDoctorSchedule(Long doctorId) {
        String url = DOCTOR_SERVICE_URL + "/doctors/" + doctorId + "/schedule";
        System.out.println("Calling Doctor-Service: " + url);

        try {
            return restTemplate.getForObject(url, String.class);
        } catch (ResourceAccessException e) {
            System.err.println("Doctor-Service is unreachable: " + e.getMessage());
            throw e;
        }
    }

    // Fallback method khi Circuit Breaker mở
    public String fallbackGetDoctorSchedule(Long doctorId, Throwable t) {
        System.err.println("=== CIRCUIT BREAKER OPEN ===");
        System.err.println("Cannot call Doctor-Service. Error: " + t.getMessage());
        return "Doctor schedule currently unavailable. Please try again later.";
    }
}