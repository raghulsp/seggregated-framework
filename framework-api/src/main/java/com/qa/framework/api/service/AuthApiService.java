package com.qa.framework.api.service;

import com.qa.framework.api.client.BaseApiClient;
import com.qa.framework.api.model.LoginRequest;
import com.qa.framework.api.model.LoginResponse;
import io.restassured.RestAssured;
import io.restassured.response.Response;

/**
 * Service class for authentication API endpoints.
 *
 * WHY a service class sits between the test and REST Assured:
 * Tests describe WHAT to verify ("login succeeds, token is returned").
 * Service classes describe HOW ("POST to /api/login with this body, return
 * the response as a typed object"). If the endpoint path changes, only this
 * class changes — not every test that calls login.
 *
 * WHY return Response (not LoginResponse) from some methods:
 * Tests that verify error scenarios need the HTTP status code AND the body.
 * Returning the raw Response gives the test full access. The typed
 * loginSuccessfully() variant is a convenience for the happy path.
 *
 * WHY extends BaseApiClient:
 * Inherits REQUEST_SPEC and RESPONSE_SPEC — no duplication of base URI,
 * headers, or logging config.
 */
public class AuthApiService extends BaseApiClient {

    private static final String LOGIN_ENDPOINT = "/api/login";

    /**
     * Performs a login request and returns the raw REST Assured Response.
     * Use this when the test needs to assert the HTTP status code directly.
     */
    public Response login(LoginRequest request) {
        return RestAssured
                .given(REQUEST_SPEC)
                .body(request)
                .when()
                .post(LOGIN_ENDPOINT)
                .then()
                .spec(RESPONSE_SPEC)
                .extract()
                .response();
    }

    /**
     * Convenience method for the happy-path login — deserializes directly to
     * LoginResponse.
     * Asserts HTTP 200 before deserializing so a failed call fails fast with a
     * clear message.
     */
    public LoginResponse loginSuccessfully(String email, String password) {
        LoginRequest request = new LoginRequest.Builder()
                .email(email)
                .password(password)
                .build();

        return login(request)
                .then()
                .statusCode(200)
                .extract()
                .as(LoginResponse.class);
    }
}
