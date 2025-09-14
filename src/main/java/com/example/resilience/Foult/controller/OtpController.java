package com.example.resilience.Foult.controller;

import io.github.resilience4j.ratelimiter.RateLimiter;
import io.github.resilience4j.ratelimiter.RateLimiterConfig;
import io.github.resilience4j.ratelimiter.RateLimiterRegistry;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.Duration;
import java.util.concurrent.ConcurrentHashMap;


@RestController
@RequestMapping("/api/otp")
public class OtpController {

    private final RateLimiterRegistry rateLimiterRegistry;
    private final ConcurrentHashMap<String, RateLimiter> userLimiters = new ConcurrentHashMap<>();

    public OtpController() {
        RateLimiterConfig config = RateLimiterConfig.custom()
                .limitForPeriod(3)                 // 3 requests
                .limitRefreshPeriod(Duration.ofMinutes(1)) // 1 minute
                .timeoutDuration(Duration.ZERO)
                .build();
        this.rateLimiterRegistry = RateLimiterRegistry.of(config);
    }

    @PostMapping("/validate")
    public String validateOtp(@RequestParam String phone, @RequestParam String otp) {
        RateLimiter limiter = userLimiters.computeIfAbsent(phone,
                key -> (RateLimiter) rateLimiterRegistry.rateLimiter(key));

        boolean allowed = limiter.acquirePermission();
        if (!allowed) {
            return "Too many OTP requests for " + phone + ". Try again in 1 minute!";
        }

        // OTP validation logic
        return "OTP " + otp + " for phone " + phone + " is validated successfully!";
    }
}


