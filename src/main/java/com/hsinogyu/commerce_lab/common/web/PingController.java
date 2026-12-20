package com.hsinogyu.commerce_lab.common.web;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Clock;
import java.time.Instant;

@RestController
public class PingController {

    private final Clock clock;

    public PingController(Clock clock) {
        this.clock = clock;
    }

    @GetMapping("/api/v1/ping")
    public PingResponse ping() {
        return new PingResponse("ok", Instant.now(clock));
    }
}
