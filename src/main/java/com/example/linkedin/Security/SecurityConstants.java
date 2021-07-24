package com.example.linkedin.Security;

public class SecurityConstants {
    public static final String SIGN_UP_URL = "/user/sign-up";
    public static final String SECRET = "SecretKeyToGenJWTs";
    public static final long EXPIRATION_TIME = 1000L*60*30;
    public static final String TOKEN_PREFIX = "Bearer ";
    public static final String HEADER_STRING = "Authorization";
}
