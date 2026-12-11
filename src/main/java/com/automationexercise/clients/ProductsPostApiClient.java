
package com.automationexercise.clients;

import com.automationexercise.constants.Routes;
import com.automationexercise.specs.ApiRequestSpec;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ProductsPostApiClient {

    private static final Logger LOGGER =
            LogManager.getLogger(ProductsPostApiClient.class);

    public Response postToAllProductsList() {

        LOGGER.info("Executing POST request against endpoint: {}",
                Routes.PRODUCTS_LIST);

        return RestAssured.given()
                .spec(ApiRequestSpec.getRequestSpec())
                .when()
                .post(Routes.PRODUCTS_LIST)
                .then()
                .extract()
                .response();
    }
}
