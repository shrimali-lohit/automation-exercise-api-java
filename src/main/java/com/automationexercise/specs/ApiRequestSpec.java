package com.automationexercise.specs;

import com.automationexercise.config.ConfigReader;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

public final class ApiRequestSpec {
    private ApiRequestSpec() {}

    public static RequestSpecification getRequestSpec() {
        return new RequestSpecBuilder()
                .setBaseUri(ConfigReader.getBaseUri())
                .setAccept(ContentType.JSON)
                .build();
    }
}