package com.potli.dto;

public class LoginResponse {
    private String token;
    private String tokenType;
    private String username;
    private String fullName;
    private String role;
    private Long expiresIn;

    public LoginResponse() {}

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final LoginResponse r = new LoginResponse();
        public Builder token(String v)      { r.token = v; return this; }
        public Builder tokenType(String v)  { r.tokenType = v; return this; }
        public Builder username(String v)   { r.username = v; return this; }
        public Builder fullName(String v)   { r.fullName = v; return this; }
        public Builder role(String v)       { r.role = v; return this; }
        public Builder expiresIn(Long v)    { r.expiresIn = v; return this; }
        public LoginResponse build()        { return r; }
    }

    public String getToken()      { return token; }
    public String getTokenType()  { return tokenType; }
    public String getUsername()   { return username; }
    public String getFullName()   { return fullName; }
    public String getRole()       { return role; }
    public Long getExpiresIn()    { return expiresIn; }
}
