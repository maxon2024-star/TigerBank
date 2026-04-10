package com.tigerbank.service;

import java.time.Duration;
import java.time.Instant;

public class TimerService {
    private Instant start;

    public void start() { start = Instant.now(); }

    public Duration stop() { return Duration.between(start, Instant.now()); }
}
