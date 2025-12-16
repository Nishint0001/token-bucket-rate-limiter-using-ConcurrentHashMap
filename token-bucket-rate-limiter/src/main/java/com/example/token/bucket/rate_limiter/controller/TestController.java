package com.example.token.bucket.rate_limiter.controller;

import com.example.token.bucket.rate_limiter.services.RateLimiterService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import jakarta.servlet.http.HttpServletRequest;

@RestController
public class TestController {
    private final RateLimiterService rateLimiterService; //di

    public TestController(RateLimiterService rateLimiterService) {
        this.rateLimiterService = rateLimiterService;
    }

    @GetMapping("/api/test")
    public ResponseEntity<String> test(HttpServletRequest request){

        String clientIp=request.getRemoteAddr();

        if(!rateLimiterService.allowRequest(clientIp)){
            return ResponseEntity.status(429).body("TOO MANY REQUEST'S PLEASE TRY AGAIN LATER");
        }
        return ResponseEntity.ok("Request Successful");
    }
}
