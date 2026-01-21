package com.duzhar.requestsystem.model;

import java.time.LocalDateTime;

public class Response {

    private final String id;
    private final Request request;
    private final String message;
    private final LocalDateTime respondedAt;

    public Response(String id, Request request, String message) {
        this.id = id;
        this.request = request;
        this.message = message;
        this.respondedAt = LocalDateTime.now();
    }
}
