package com.sumo.resilienceretry.controller;

import com.sumo.resilienceretry.service.ResilienceService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/reliable")
@CrossOrigin
public class ReliableApi {
    private static final Logger LOG = LoggerFactory.getLogger(ReliableApi.class);

    private final ResilienceService service;

    public ReliableApi(ResilienceService service) {
        this.service = service;
    }

    /**
     * Trigger to start the whole retrying request process. Hit this endpoint in a browser
     *
     * @return  The message from the API server
     */
    @GetMapping("/web")
    public String web() {
        LOG.info("got request from the outside world...");

        return this.service.makeRequest()
                .doOnSuccess(s -> LOG.info("success: {}", s))
                .doOnError(err -> LOG.warn("error: ", err))
                .block();
    }

}
