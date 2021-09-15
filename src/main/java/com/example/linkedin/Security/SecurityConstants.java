package com.example.linkedin.Security;

public class SecurityConstants {
    public static final Integer ONE_SECOND = 1000;
    public static final Integer ONE_MINUTE = ONE_SECOND*60;
    public static final Integer ONE_HOUR = ONE_MINUTE*60;
    public static final Integer ONE_DAY = ONE_HOUR*24;
    public static final Integer ONE_WEEK = ONE_DAY*7;
    public static final Integer ONE_MONTH = ONE_WEEK*4;
    public static final String SIGN_UP_URL = "/user/sign-up";
    public static final String SECRET = "SecretKeyToGenJWTs";
    public static final long EXPIRATION_TIME = ONE_MONTH*2;
    public static final String TOKEN_PREFIX = "Bearer ";
    public static final String HEADER_STRING = "Authorization";
}
