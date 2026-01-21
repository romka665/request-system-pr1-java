package com.duzhar.requestsystem.model;

import java.time.LocalDateTime;

public class Request {

    private final String id;
    private final User user;
    private final RequestType type;
    private final String text;
    private final LocalDateTime createdAt;

    public Request(String id, User user, RequestType type, String text) {
        this.id = id;
        this.user = user;
        this.type = type;
        this.text = text;
        this.createdAt = LocalDateTime.now();
    }
}
