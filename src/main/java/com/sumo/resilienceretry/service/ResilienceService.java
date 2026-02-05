package com.sumo.resilienceretry.service;

import com.sumo.resilienceretry.client.ReallyGoodClient;
import io.github.resilience4j.core.IntervalFunction;
import io.github.resilience4j.reactor.retry.RetryOperator;
import io.github.resilience4j.retry.Retry;
import io.github.resilience4j.retry.RetryConfig;
import io.github.resilience4j.retry.RetryRegistry;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClientRequestException;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import reactor.core.publisher.Mono;

@Component
public class ResilienceService {
    /**
     * Time to backoff after the initial request
     */
    private static final int INITIAL_BACKOFF_MS = 500;

    /**
     * Backoff time multiplier
     */
    private static final int BACKOFF_MULTIPLIER = 2;

    /**
     * Maximum number of requests to attempt before giving up
     */
    private static final int MAX_ATTEMPTS = 5;

    private final ReallyGoodClient client;

    public ResilienceService(ReallyGoodClient client) {
        this.client = client;
    }

    /**
     * Creates a request to the API service and uses retries with exponential backoff to retry failed calls
     * <br>
     * Retry mechanism is implemented using resilient4j's Retry
     *
     * @return  The result of the API call
     */
    public Mono<String> makeRequest() {
        // create a configuration for a retry
        RetryConfig retryConfig = RetryConfig.custom()
                .maxAttempts(MAX_ATTEMPTS)
                .intervalFunction(IntervalFunction.ofExponentialBackoff(INITIAL_BACKOFF_MS, BACKOFF_MULTIPLIER))
                .retryExceptions(WebClientResponseException.class, WebClientRequestException.class)
                .build();

        // register the retry config into this registry, then create a retry instance
        Retry retry = RetryRegistry.of(retryConfig).retry("myRetry");

        return this.client.getApiResponse().transformDeferred(RetryOperator.of(retry));
    }

}
