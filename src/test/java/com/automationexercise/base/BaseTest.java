
package com.automationexercise.base;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.restassured.response.Response;

public class BaseTest {

    private ObjectMapper mapper = new ObjectMapper();

    protected JsonNode parseResponse(Response response) {
        try {
            return mapper.readTree(response.asString());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
