
package com.automationexercise.tests;

import com.automationexercise.base.BaseTest;
import com.automationexercise.clients.ProductApiClient;
import com.fasterxml.jackson.databind.JsonNode;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class ProductsTest extends BaseTest {

    private ProductApiClient productApiClient;

    @BeforeClass
    public void setUp() {
        productApiClient = new ProductApiClient();
    }

    @Test(description = "Verify Get All Products List API")
    public void verifyGetAllProductsList() {

        Response response = productApiClient.getAllProductsList();

        Assert.assertEquals(
                response.getStatusCode(),
                200,
                "Unexpected HTTP status code"
        );

        JsonNode responseBody = parseResponse(response);

        Assert.assertEquals(
                responseBody.path("responseCode").asInt(),
                200,
                "Unexpected API response code"
        );

        JsonNode products = responseBody.path("products");

        Assert.assertTrue(
                products.isArray() && !products.isEmpty(),
                "Products list should not be empty"
        );

        products.forEach(product -> {
            Assert.assertTrue(
                    product.path("id").asInt() > 0,
                    "Invalid product ID"
            );

            Assert.assertFalse(
                    product.path("name").asText().isBlank(),
                    "Product name is missing"
            );

            Assert.assertFalse(
                    product.path("brand").asText().isBlank(),
                    "Product brand is missing"
            );

            Assert.assertFalse(
                    product.path("category")
                            .path("category")
                            .asText().isBlank(),
                    "Product category is missing"
            );
        });
    }
}
