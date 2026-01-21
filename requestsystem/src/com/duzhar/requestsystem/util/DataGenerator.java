package com.duzhar.requestsystem.util;

import com.duzhar.requestsystem.model.Request;
import com.duzhar.requestsystem.model.RequestType;
import com.duzhar.requestsystem.model.Response;
import com.duzhar.requestsystem.model.User;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import net.datafaker.Faker;

public class DataGenerator {

    private static final Faker faker = new Faker();

    public static List<Response> generateResponses(int count) {
        List<Response> responses = new ArrayList<>();

        RequestType type = new RequestType(UUID.randomUUID().toString(), "Інформаційний");

        for (int i = 0; i < count; i++) {
            User user = new User(
                  UUID.randomUUID().toString(),
                  faker.name().fullName(),
                  faker.internet().emailAddress()
            );

            Request request = new Request(
                  UUID.randomUUID().toString(),
                  user,
                  type,
                  faker.lorem().sentence()
            );

            responses.add(new Response(
                  UUID.randomUUID().toString(),
                  request,
                  faker.lorem().paragraph()
            ));
        }
        return responses;
    }
}