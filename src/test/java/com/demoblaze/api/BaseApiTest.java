package com.demoblaze.api;

import io.restassured.RestAssured;
import org.testng.annotations.BeforeClass;

public class BaseApiTest {

    protected static final String BASE_URI = "https://api.demoblaze.com";

    @BeforeClass
    public void setUpApi() {
        RestAssured.baseURI = BASE_URI;
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
    }
}
