package com.qa.framework.api.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * Response body model for POST /api/login.
 *
 * Successful response:  {"token": "QpwL5tpe83ilfN2"}
 * Failed response:      {"error": "Missing password"}
 *
 * WHY @JsonIgnoreProperties(ignoreUnknown = true):
 * APIs evolve — new fields appear without notice. Without this annotation,
 * Jackson throws UnrecognizedPropertyException on any unknown field, making
 * tests brittle to API additions that don't affect the behaviour under test.
 *
 * WHY no-arg constructor + setters (not Builder):
 * Jackson deserializes by constructing an empty object then setting fields.
 * It needs either a no-arg constructor + setters, or @JsonCreator on a constructor.
 * The no-arg + setter pattern is less verbose for response models which are
 * written by the framework, not by test authors.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class LoginResponse {

    private String token;
    private String error;

    public LoginResponse() {}

    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }

    public String getError() { return error; }
    public void setError(String error) { this.error = error; }

    public boolean isSuccessful() {
        return token != null && !token.isEmpty();
    }
}
