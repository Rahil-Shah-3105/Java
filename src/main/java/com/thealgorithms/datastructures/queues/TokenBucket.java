package com.thealgorithms.datastructures.queues;

import java.util.concurrent.TimeUnit;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * TokenBucket implements a token bucket rate limiter algorithm.
 * This class is used to control the rate of requests in a distributed system.
 * It allows a certain number of requests (tokens) to be processed in a time frame,
 * based on the defined refill rate.
 *
 * Applications: Computer networks, API rate limiting, distributed systems, etc.
 *
 * @author Hardvan
 */
public final class TokenBucket {
	private static final Logger log = LoggerFactory.getLogger(TokenBucket.class);
    private final int maxTokens;
    private final int refillRate; // tokens per second
    private int tokens;
    private long lastRefill; // Timestamp in nanoseconds

    /**
     * Constructs a TokenBucket instance.
     *
     * @param maxTokens  Maximum number of tokens the bucket can hold.
     * @param refillRate The rate at which tokens are refilled (tokens per second).
     */
    public TokenBucket(int maxTokens, int refillRate) {
		log.debug(">>> Entering TokenBucket(maxTokens=<redacted>,refillRate={})", refillRate);
        this.maxTokens = maxTokens;
		log.debug("TokenBucket(maxTokens=<redacted>,refillRate={}): this.maxTokens → {}", refillRate, this.maxTokens);
        this.refillRate = refillRate;
        this.tokens = maxTokens;
        this.lastRefill = System.nanoTime();
		log.debug("<<< Exiting TokenBucket(maxTokens=<redacted>,refillRate={})", refillRate);
    }

    /**
     * Attempts to allow a request based on the available tokens.
     * If a token is available, it decrements the token count and allows the request.
     * Otherwise, the request is denied.
     *
     * @return true if the request is allowed, false if the request is denied.
     */
    public synchronized boolean allowRequest() {
		log.debug(">>> Entering allowRequest()");
        refillTokens();
        if (tokens > 0) {
            tokens--;
		log.debug("<<< Exiting allowRequest()");
            return true;
        }
        return false;
    }

    /**
     * Refills the tokens based on the time elapsed since the last refill.
     * The number of tokens to be added is calculated based on the elapsed time
     * and the refill rate, ensuring the total does not exceed maxTokens.
     */
    private void refillTokens() {
		log.debug(">>> Entering refillTokens()");
		log.debug("refillTokens(): tokens → {}", tokens);
        long now = System.nanoTime();
        long tokensToAdd = (now - lastRefill) / TimeUnit.SECONDS.toNanos(1) * refillRate;
		log.debug("refillTokens(): tokensToAdd → {}", tokensToAdd);
        tokens = Math.min(maxTokens, tokens + (int) tokensToAdd);
        lastRefill = now;
		log.debug("<<< Exiting refillTokens()");
    }
}
