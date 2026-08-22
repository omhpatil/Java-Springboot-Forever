package com.main.service;

import org.springframework.cloud.client.circuitbreaker.CircuitBreakerFactory;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class DataService {

    private final CircuitBreakerFactory<?, ?> circuitBreakerFactory;
    private final Random random = new Random();

    public DataService(CircuitBreakerFactory<?, ?> circuitBreakerFactory) {
        this.circuitBreakerFactory = circuitBreakerFactory;
    }

    public String getData() {

        return circuitBreakerFactory
                .create("redisService")
                .run(
                        this::getDataFromRedis,
                        throwable -> getDataFromDB()
                );
    }

    private String getDataFromRedis() {

        System.out.println("** Redis method called **");

        // 50% chance of failure
        if (random.nextInt(10) < 5) {
            throw new RuntimeException("Redis Server Is Down");
        }

        return "Data accessed from Redis (main logic)";
    }

    private String getDataFromDB() {

        System.out.println("** DB fallback method called **");

        return "Data accessed from Database (fallback logic)";
    }
}