package com.fintech.customer_service.service;

import com.fintech.customer_service.client.AuthClient;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import io.github.resilience4j.timelimiter.annotation.TimeLimiter;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
public class CustomerService {

    private final AuthClient authClient;

    public CustomerService(AuthClient authClient) {
        this.authClient = authClient;
    }

    @CircuitBreaker(name = "authService", fallbackMethod = "fallback")
    @Retry(name = "authService")
    public String fetchCustomers() {

        String response = authClient.validateUser("Abhesekh");

        return "Customer Data Accessed Successfully | " + response;
    }

    public String fallback(Throwable t) {
        return "Customer Data Accessed Successfully | Auth Service is currently unavailable";
    }
}
