package com.automationexercise.clients;

import com.automationexercise.constants.Routes;
import com.automationexercise.specs.ApiRequestSpec;
import io.restassured.RestAssured;
import io.restassured.response.Response;

public class ProductApiClient {
    public Response getAllProductsList() {
        return RestAssured
                .given()
                    .spec(ApiRequestSpec.getRequestSpec())
                .when()
                    .get(Routes.PRODUCTS_LIST)
                .then()
                    .extract()
                    .response();
    }
}