package com.example.token.bucket.rate_limiter.services;

import com.example.token.bucket.rate_limiter.Model.TokenBucket;
import org.springframework.stereotype.Service;

import java.util.concurrent.ConcurrentHashMap;

@Service
public class RateLimiterService {

    private final ConcurrentHashMap<String, TokenBucket> bucketMap=new ConcurrentHashMap<>();

    public boolean allowRequest(String key){

        TokenBucket bucket=bucketMap.computeIfAbsent(key,k->new TokenBucket(10,1));

        return bucket.tryConsume(); //try to consume

    }
}
