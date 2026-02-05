package com.sumo.apiserver.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Duration;
import java.time.Instant;

@RestController
@RequestMapping("/questionable")
@CrossOrigin
public class QuestionableApi {
    private static final Logger LOG = LoggerFactory.getLogger(QuestionableApi.class);

    /**
     * Reset the elapsed time after 10 seconds of no requests
     */
    private static final int RESET_THRESHOLD = 10000;

    private Instant lastRequest = null;

    /**
     * An endpoint that will return an error.
     *
     * @return  Lol
     */
    @GetMapping("/endpoint")
    public ResponseEntity<String> endpoint() {
        Instant now = Instant.now();
        if (lastRequest == null) {
            lastRequest = now;
        }

        long delta = Duration.between(lastRequest, now).toMillis();
        if (delta > RESET_THRESHOLD) {
            LOG.info("--------------");
            delta = 0;
        }

        LOG.info("last request: {}ms ago", delta);


        lastRequest = now;

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("There was a 'problem' hehe. delta:" + delta + "ms");
    }

}
