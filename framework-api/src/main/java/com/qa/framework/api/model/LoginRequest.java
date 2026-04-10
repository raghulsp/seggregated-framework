package com.qa.framework.api.model;

/**
 * Request body model for POST /api/login.
 *
 * WHY a POJO instead of a raw Map or String:
 * A typed model is refactor-safe — if the field is renamed, the compiler catches
 * every usage. A Map<String, String> silently accepts any key; a typo ("eamil")
 * causes a runtime failure, not a compile error.
 *
 * Jackson serializes this to: {"email":"...","password":"..."}
 *
 * WHY Builder pattern:
 * Constructors with multiple String parameters are error-prone — argument order
 * matters and is invisible at the call site. The builder makes it explicit:
 *   new LoginRequest.Builder().email("x").password("y").build()
 */
public class LoginRequest {

    private final String email;
    private final String password;

    private LoginRequest(Builder builder) {
        this.email = builder.email;
        this.password = builder.password;
    }

    public String getEmail() { return email; }
    public String getPassword() { return password; }

    public static class Builder {
        private String email;
        private String password;

        public Builder email(String email) {
            this.email = email;
            return this;
        }

        public Builder password(String password) {
            this.password = password;
            return this;
        }

        public LoginRequest build() {
            return new LoginRequest(this);
        }
    }
}
