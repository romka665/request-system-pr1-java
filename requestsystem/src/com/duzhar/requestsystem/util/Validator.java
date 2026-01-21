package com.duzhar.requestsystem.util;

public class Validator {

    public static void notBlank(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(fieldName + " не може бути порожнім");
        }
    }

    public static void email(String email) {
        if (!email.contains("@")) {
            throw new IllegalArgumentException("Некоректний email");
        }
    }
}
