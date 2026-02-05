package com.sumo.resilienceretry.client;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.resilience.annotation.Retryable;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Component
public class ReallyGoodClient {
    private static final Logger LOG = LoggerFactory.getLogger(ReallyGoodClient.class);

    private final WebClient client;

    public ReallyGoodClient(WebClient.Builder builder) {
        this.client = builder.baseUrl("http://localhost:8081").build();
    }

    public Mono<String> getApiResponse() {
        LOG.info("making request");

        return this.client.get()
                .uri("/questionable/endpoint")
                .accept(MediaType.TEXT_PLAIN)
                .retrieve()
                .bodyToMono(String.class)
                .map(String::valueOf);
    }

}
