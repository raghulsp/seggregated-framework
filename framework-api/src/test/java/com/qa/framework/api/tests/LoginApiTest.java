package com.qa.framework.api.tests;

import com.qa.framework.api.model.LoginRequest;
import com.qa.framework.api.model.LoginResponse;
import com.qa.framework.api.service.AuthApiService;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

/**
 * API tests for the login endpoint.
 *
 * WHY TestNG directly (no Cucumber):
 * API tests validate contracts — status codes, response schemas, field values.
 * They don't benefit from Gherkin's business-readable layer; the test method
 * name IS the spec. Cucumber adds indirection without adding clarity here.
 *
 * WHY @BeforeClass (not @BeforeMethod):
 * AuthApiService is stateless — it holds no driver, no session, no per-test
 * state. One instance per class is enough and avoids unnecessary object creation.
 *
 * WHY assert token is not null AND not empty (two checks):
 * not null — Jackson would leave it null if the field was absent in JSON
 * not empty — guards against a server bug returning {"token": ""}
 */
public class LoginApiTest {

    private AuthApiService authApiService;

    @BeforeClass
    public void setUp() {
        authApiService = new AuthApiService();
    }

    @Test(description = "Valid credentials return HTTP 200 and a non-empty token")
    public void testSuccessfulLogin() {
        LoginResponse response = authApiService.loginSuccessfully(
                "eve.holt@reqres.in",
                "cityslicka"
        );

        Assert.assertNotNull(response.getToken(), "Token should not be null");
        Assert.assertFalse(response.getToken().isEmpty(), "Token should not be empty");
    }

    @Test(description = "Missing password returns HTTP 400 and an error message")
    public void testLoginWithMissingPassword() {
        LoginRequest request = new LoginRequest.Builder()
                .email("eve.holt@reqres.in")
                .build();  // password intentionally omitted

        Response response = authApiService.login(request);

        Assert.assertEquals(response.statusCode(), 400,
                "Expected HTTP 400 for missing password");

        LoginResponse body = response.as(LoginResponse.class);
        Assert.assertNotNull(body.getError(), "Error message should be present");
        Assert.assertEquals(body.getError(), "Missing password");
    }

    @Test(description = "Unknown user returns HTTP 400 and an error message")
    public void testLoginWithUnknownUser() {
        LoginRequest request = new LoginRequest.Builder()
                .email("unknown@reqres.in")
                .password("password123")
                .build();

        Response response = authApiService.login(request);

        Assert.assertEquals(response.statusCode(), 400,
                "Expected HTTP 400 for unknown user");

        LoginResponse body = response.as(LoginResponse.class);
        Assert.assertNotNull(body.getError(), "Error message should be present");
        Assert.assertEquals(body.getError(), "user not found");
    }
}
