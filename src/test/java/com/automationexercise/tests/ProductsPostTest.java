package com.automationexercise.tests;

import com.automationexercise.clients.ProductsPostApiClient;
import com.automationexercise.constants.Routes;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.restassured.response.Response;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class ProductsPostTest {

    private static final Logger LOGGER = LogManager.getLogger(ProductsPostTest.class);
    private static final int EXPECTED_HTTP_STATUS = 200;
    private static final int EXPECTED_JSON_RESPONSE_CODE = 405;
    private static final String EXPECTED_ERROR_MESSAGE = "This request method is not supported.";
    private static final String EXPECTED_CONTENT_TYPE_FRAGMENT = "text/html";

    private ProductsPostApiClient productsPostApiClient;
    private ObjectMapper objectMapper;

    @BeforeClass(alwaysRun = true)
    public void setUp() {
        productsPostApiClient = new ProductsPostApiClient();
        objectMapper = new ObjectMapper();
    }

    @Test(description = "TC_API_002_001: Verify POST All Products List returns HTTP 200 with JSON responseCode 405 and error message")
    public void verifyPostAllProductsList() {
        Response response = productsPostApiClient.postToAllProductsList();
        int actualHttpStatus = response.getStatusCode();
        String contentType = response.getContentType();
        String responseBody = response.asString();

        LOGGER.info("TC_API_002_001 | Endpoint: {} | HTTP Status: {} | Content-Type: {} | Body: {}",
                Routes.PRODUCTS_LIST, actualHttpStatus, contentType, responseBody);

        Assert.assertEquals(actualHttpStatus, EXPECTED_HTTP_STATUS, "Unexpected HTTP status code.");

        JsonNode root = parseJsonBody(responseBody);
        Assert.assertEquals(root.path("responseCode").asInt(), EXPECTED_JSON_RESPONSE_CODE,
                "Unexpected JSON responseCode.");
        Assert.assertEquals(root.path("message").asText(), EXPECTED_ERROR_MESSAGE,
                "Unexpected error message.");
    }

    @Test(description = "TC_API_002_002: Verify Response Content-Type header contains text/html")
    public void verifyResponseContentType() {
        Response response = productsPostApiClient.postToAllProductsList();
        int actualHttpStatus = response.getStatusCode();
        String contentType = response.getContentType();

        LOGGER.info("TC_API_002_002 | Endpoint: {} | HTTP Status: {} | Content-Type: {}",
                Routes.PRODUCTS_LIST, actualHttpStatus, contentType);

        Assert.assertNotNull(contentType, "Response Content-Type header must not be null.");
        Assert.assertFalse(contentType.isBlank(), "Response Content-Type header must not be blank.");
        Assert.assertTrue(contentType.toLowerCase().contains(EXPECTED_CONTENT_TYPE_FRAGMENT),
                "Expected Content-Type to contain '" + EXPECTED_CONTENT_TYPE_FRAGMENT + "' but got: " + contentType);
    }

    @Test(description = "TC_API_002_003: Verify Error Response Body structure and message using Jackson")
    public void verifyErrorResponseBody() {
        Response response = productsPostApiClient.postToAllProductsList();
        int actualHttpStatus = response.getStatusCode();
        String contentType = response.getContentType();
        String responseBody = response.asString();

        LOGGER.info("TC_API_002_003 | Endpoint: {} | HTTP Status: {} | Content-Type: {} | Body: {}",
                Routes.PRODUCTS_LIST, actualHttpStatus, contentType, responseBody);

        Assert.assertNotNull(responseBody, "Response body must not be null.");
        Assert.assertFalse(responseBody.isBlank(), "Response body must not be blank.");

        JsonNode root = parseJsonBody(responseBody);
        Assert.assertTrue(root.has("responseCode"), "Response JSON must contain 'responseCode' field.");
        Assert.assertEquals(root.path("responseCode").asInt(), EXPECTED_JSON_RESPONSE_CODE,
                "Unexpected JSON 'responseCode'.");
        Assert.assertTrue(root.has("message"), "Response JSON must contain 'message' field.");
        Assert.assertEquals(root.path("message").asText(), EXPECTED_ERROR_MESSAGE,
                "Unexpected JSON 'message'.");
    }

    private JsonNode parseJsonBody(String responseBody) {
        try {
            return objectMapper.readTree(responseBody);
        } catch (JsonProcessingException ex) {
            throw new AssertionError("Failed to parse raw response body as JSON: " + responseBody, ex);
        }
    }
}