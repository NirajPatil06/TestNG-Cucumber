package com.creatio.crm.framework.api.commons;


import com.creatio.crm.framework.utilies.PropUtil;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;

import java.util.Properties;
import java.util.concurrent.TimeUnit;

import static io.restassured.RestAssured.given;


/**
 * The ApiCommons class provides common utility methods for API testing.
 * It includes methods to send HTTP requests, verify response status codes,
 * response messages, response times, response bodies, and headers.
 */
public class ApiCommons {

    /**
     * Stores the HTTP response received from the API.
     */
    public static Response response = null;

    /**
     * Loads properties from the configuration file (Config.properties).
     */
    public static Properties prop = PropUtil.readData("Config.properties");

    /**
     * Sends an HTTP request to the specified endpoint and stores the response.
     *
     * @param requestType The type of HTTP request (e.g., GET, POST, PUT, PATCH, DELETE).
     * @param endPoint    The API endpoint to send the request to.
     * @param requestBody The request body (used for POST, PUT, and PATCH requests).
     */
    public static void getResponse(String requestType, String endPoint, String requestBody) {
        RestAssured.baseURI = prop.getProperty("api_base_url");
        String token = prop.getProperty("api_token");
        switch (requestType.toUpperCase()) {
            case "GET":
                response = given().headers("accept", "application/vnd.github+json").headers("Authorization", token)
                        .when().get(endPoint);
                break;
            case "POST":
                response = given().headers("accept", "application/vnd.github+json").headers("Authorization", token).body(requestBody)
                        .when().post(endPoint);
                break;
            case "PUT":
                response = given().headers("accept", "application/vnd.github+json").headers("Authorization", token).body(requestBody)
                        .when().put(endPoint);
                break;
            case "PATCH":
                response = given().headers("accept", "application/vnd.github+json").headers("Authorization", token).body(requestBody)
                        .when().patch(endPoint);
                break;
            case "DELETE":
                response = given().headers("accept", "application/vnd.github+json").headers("Authorization", token)
                        .when().delete(endPoint);
                break;
            default:
                System.out.println("Invalid request type");
        }
    }

    /**
     * Verifies that the HTTP response status code matches the expected status code.
     *
     * @param expectedStatusCode The expected HTTP status code.
     */
    public static void verifyStatusCode(int expectedStatusCode) {
        int actualStatusCode = response.getStatusCode();
        Assert.assertEquals(actualStatusCode, expectedStatusCode);
    }

    /**
     * Verifies that the HTTP response status message contains the expected message.
     *
     * @param expectedStatusMessage The expected status message.
     */
    public static void verifyStatusMessage(String expectedStatusMessage) {
        String actualStatusMessage = response.getStatusLine();
        Assert.assertTrue(actualStatusMessage.contains(expectedStatusMessage));
    }

    /**
     * Verifies that the HTTP response time is less than or equal to the expected response time.
     *
     * @param expectedResponseTime The maximum expected response time in milliseconds.
     */
    public static void verifyResponseTime(long expectedResponseTime) {
        long actualResponseTime = response.getTimeIn(TimeUnit.SECONDS);
        Assert.assertTrue(actualResponseTime <= expectedResponseTime);
    }

    /**
     * Verifies that the HTTP response body contains the expected value for a specific key.
     *
     * @param key           The key to look for in the response body.
     * @param expectedValue The expected value associated with the key.
     */
    public static void verifyResponseBody(String key, String expectedValue) {
        String actualValue = response.getBody().jsonPath().getString(key);
        Assert.assertEquals(actualValue, expectedValue);
    }

    /**
     * Verifies that the HTTP response body contains a specific key.
     *
     * @param key The key to look for in the response body.
     */
    public static void verifyResponseBodyContainsKey(String key) {
        String actualKey = response.getBody().jsonPath().get(key);
        Assert.assertNotNull(actualKey);
    }

    /**
     * Verifies that the HTTP response header contains the expected value for a specific key.
     *
     * @param key           The name of the header to verify.
     * @param expectedValue The expected value of the header.
     */
    public static void verifyResponseHeader(String key, String expectedValue) {
        String actualValue = response.getHeader(key);
        Assert.assertEquals(actualValue, expectedValue);
    }

}