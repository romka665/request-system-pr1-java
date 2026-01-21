package com.duzhar.requestsystem.model;

import java.time.LocalDateTime;

public class Processing {

    private final String id;
    private final Request request;
    private final String result;
    private final LocalDateTime processedAt;

    public Processing(String id, Request request, String result) {
        this.id = id;
        this.request = request;
        this.result = result;
        this.processedAt = LocalDateTime.now();
    }
}

