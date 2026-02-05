package com.sumo.resilienceretry;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ResilienceRetryApplication {
    private static final Logger LOG = LoggerFactory.getLogger(ResilienceRetryApplication.class);

    public static void main(String[] args) {
        SpringApplication.run(ResilienceRetryApplication.class, args);

        LOG.info("client started");
    }

}
