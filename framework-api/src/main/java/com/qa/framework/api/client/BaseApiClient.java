package com.qa.framework.api.client;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

/**
 * Base REST Assured client — owns the shared request and response specifications.
 *
 * WHY RequestSpecification / ResponseSpecification:
 * Every API call in this framework needs the same base URI, content type, and
 * logging. Without a shared spec, each test would repeat those 3-4 lines.
 * Builder pattern (RequestSpecBuilder) lets us assemble the spec once and
 * reuse it across all service classes.
 *
 * WHY ResponseSpecification:
 * Asserting that every response has a valid HTTP status (2xx by default) and
 * content type in one place — service classes only assert business logic on top.
 *
 * WHY static specs:
 * Specs are stateless config objects. They don't hold request/response data —
 * REST Assured copies them per call. Static is safe and avoids re-building on
 * every instantiation.
 *
 * NOTE: Base URI is hardcoded for now. Step 6 (ConfigReader) will read this
 * from config.properties so it can be switched per environment (dev/staging/prod).
 */
public abstract class BaseApiClient {

    private static final String BASE_URI = "https://reqres.in";

    protected static final RequestSpecification REQUEST_SPEC;
    protected static final ResponseSpecification RESPONSE_SPEC;

    static {
        REQUEST_SPEC = new RequestSpecBuilder()
                .setBaseUri(BASE_URI)
                .setContentType(ContentType.JSON)
                .setAccept(ContentType.JSON)
                .log(LogDetail.ALL)          // logs method, URI, headers, body
                .build();

        RESPONSE_SPEC = new ResponseSpecBuilder()
                .log(LogDetail.ALL)          // logs status, headers, body on every response
                .build();

        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
    }
}
