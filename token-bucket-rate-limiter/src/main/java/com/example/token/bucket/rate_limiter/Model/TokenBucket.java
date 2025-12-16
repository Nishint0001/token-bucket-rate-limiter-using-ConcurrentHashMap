package com.example.token.bucket.rate_limiter.Model;

public class TokenBucket {

    private final long capacity;
    private final long refillRate;

    private double tokens;
    private long lastRefillTimestamp;


    public TokenBucket(long capacity, long refillRate) {
        this.capacity = capacity;
        this.refillRate = refillRate;
        this.tokens=capacity;
        this.lastRefillTimestamp=System.nanoTime();
    }

    // synchronized = thread safe --remaining ke liye lock hojyega..
    public synchronized boolean tryConsume(){
        refill();

        if(tokens>=1){
            tokens-=1;
            return true;
        }
        return false; //if not
    }

    private void refill(){
        long now=System.nanoTime();
        double secondPassed=(now-lastRefillTimestamp)/1000000000.0;

        double tokenToAdd=secondPassed*refillRate;
        tokens=Math.min(capacity,tokens+tokenToAdd);

        lastRefillTimestamp=now;
    }
}
