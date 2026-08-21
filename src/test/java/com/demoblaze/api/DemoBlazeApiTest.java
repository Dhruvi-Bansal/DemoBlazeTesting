package com.demoblaze.api;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

import java.util.UUID;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class DemoBlazeApiTest extends BaseApiTest {

    private String username;
    private String password;
    private String authToken;

    /**
     * Creates a unique DemoBlaze user and logs in.
     * This runs once before all test methods.
     */
    @BeforeClass
    public void setupAuthenticatedUser() {

        // Generate unique credentials
        username = "api_" +
                UUID.randomUUID()
                   .toString()
                   .replace("-", "")
                   .substring(0, 10);

        password = "ApiTest@123";

        System.out.println("========================================");
        System.out.println("API Test User");
        System.out.println("Username: " + username);
        System.out.println("Password: " + password);
        System.out.println("========================================");

        // -----------------------------
        // STEP 1: SIGNUP
        // -----------------------------

        String signupBody = String.format("""
                {
                    "username": "%s",
                    "password": "%s"
                }
                """, username, password);

        Response signupResponse =
                given()
                    .contentType(ContentType.JSON)
                    .body(signupBody)
                .when()
                    .post("/signup");

        System.out.println("Signup Response: "
                + signupResponse.asString());

        Assert.assertEquals(
                signupResponse.statusCode(),
                200,
                "Signup API should return HTTP 200. Response: "
                        + signupResponse.asString()
        );

        // -----------------------------
        // STEP 2: LOGIN
        // -----------------------------

        String loginBody = String.format("""
                {
                    "username": "%s",
                    "password": "%s"
                }
                """, username, password);

        Response loginResponse =
                given()
                    .contentType(ContentType.JSON)
                    .body(loginBody)
                .when()
                    .post("/login");

        System.out.println("Login Response: "
                + loginResponse.asString());

        Assert.assertEquals(
                loginResponse.statusCode(),
                200,
                "Login API should return HTTP 200. Response: "
                        + loginResponse.asString()
        );

        // Extract Auth_token
        String loginResponseBody = loginResponse.asString();

        Assert.assertTrue(
                loginResponseBody.contains("Auth_token:"),
                "Login response should contain Auth_token. Response: "
                        + loginResponseBody
        );

        authToken = loginResponseBody
                .replace("\"", "")
                .replace("Auth_token:", "")
                .trim();

        Assert.assertNotNull(
                authToken,
                "Auth_token was not returned during setup. Response: "
                        + loginResponseBody
        );

        Assert.assertFalse(
                authToken.isEmpty(),
                "Auth_token should not be empty."
        );

        System.out.println("Extracted Auth Token: " + authToken);

        Assert.assertFalse(
                authToken.isEmpty(),
                "Auth_token should not be empty."
        );

        System.out.println("Auth Token generated successfully.");
        System.out.println("========================================");
    }

    // =========================================================
    // TEST 1 - GET ALL PRODUCTS
    // =========================================================

    @Test(priority = 1)
    public void verifyGetAllProducts() {

        given()
            .accept(ContentType.JSON)

        .when()
            .get("/entries")

        .then()
            .statusCode(200)
            .contentType(ContentType.JSON)
            .body("Items", not(empty()))
            .body("Items.id", everyItem(notNullValue()))
            .body("Items.title", everyItem(not(emptyString())));
    }

    // =========================================================
    // TEST 2 - GET PRODUCTS BY CATEGORY
    // =========================================================

    @Test(priority = 2)
    public void verifyGetProductsByCategory() {

        String requestBody = """
                {
                    "cat": "phone"
                }
                """;

        given()
            .contentType(ContentType.JSON)
            .body(requestBody)

        .when()
            .post("/bycat")

        .then()
            .statusCode(200)
            .contentType(ContentType.JSON)
            .body("Items", not(empty()))
            .body("Items.id", everyItem(notNullValue()));
    }

    // =========================================================
    // TEST 3 - PRODUCT DETAILS
    // =========================================================

    @Test(priority = 3)
    public void verifyProductDetails() {

        String requestBody = """
                {
                    "id": "1"
                }
                """;

        given()
            .contentType(ContentType.JSON)
            .body(requestBody)

        .when()
            .post("/view")

        .then()
            .statusCode(200)
            .contentType(ContentType.JSON)
            .body("id", equalTo(1))
            .body("title", not(emptyString()))
            .body("price", notNullValue())
            .body("category", not(emptyString()));
    }

    // =========================================================
    // TEST 4 - DUPLICATE SIGNUP
    // =========================================================

    @Test(priority = 4)
    public void verifyDuplicateSignup() {

        // Use the SAME username/password created during setup
        String requestBody = String.format("""
                {
                    "username": "%s",
                    "password": "%s"
                }
                """, username, password);

        Response response =
                given()
                    .contentType(ContentType.JSON)
                    .body(requestBody)

                .when()
                    .post("/signup");

        System.out.println("Duplicate Signup Response: "
                + response.asString());

        Assert.assertEquals(
                response.statusCode(),
                200,
                "Duplicate signup should return HTTP 200."
        );

        Assert.assertTrue(
                response.asString().toLowerCase().contains("exist"),
                "Duplicate signup response should indicate that the user exists. "
                        + "Response: " + response.asString()
        );
    }

    // =========================================================
    // TEST 5 - VALID LOGIN
    // =========================================================

    @Test(priority = 5)
    public void verifyValidLogin() {

        String loginBody = String.format("""
                {
                    "username": "%s",
                    "password": "%s"
                }
                """, username, password);

        Response response =
                given()
                    .contentType(ContentType.JSON)
                    .body(loginBody)

                .when()
                    .post("/login");

        System.out.println("Valid Login Response: "
                + response.asString());

        Assert.assertEquals(
                response.statusCode(),
                200,
                "Valid login should return HTTP 200."
        );

        String loginResponseBody = response.asString();

        Assert.assertTrue(
                loginResponseBody.contains("Auth_token:"),
                "Login should return an Auth_token. Response: "
                        + loginResponseBody
        );

        String token = loginResponseBody
                .replace("\"", "")
                .replace("Auth_token:", "")
                .trim();

        Assert.assertNotNull(
                token,
                "Auth_token should not be null. Response: "
                        + loginResponseBody
        );

        Assert.assertFalse(
                token.isEmpty(),
                "Auth_token should not be empty."
        );

        authToken = token;

        System.out.println("Extracted Auth Token: " + authToken);

        Assert.assertNotNull(
                token,
                "Login should return an Auth_token. Response: "
                        + response.asString()
        );

        Assert.assertFalse(
                token.isEmpty(),
                "Auth_token should not be empty."
        );

        // Update token in case DemoBlaze generates a new one
        authToken = token;

        System.out.println("Valid login successful.");
    }

    // =========================================================
    // TEST 6 - INVALID LOGIN
    // =========================================================

    @Test(priority = 6)
    public void verifyInvalidLogin() {

        String requestBody = """
                {
                    "username": "invalid_api_user_12345",
                    "password": "WrongPassword@123"
                }
                """;

        Response response =
                given()
                    .contentType(ContentType.JSON)
                    .body(requestBody)

                .when()
                    .post("/login");

        System.out.println("Invalid Login Response: "
                + response.asString());

        Assert.assertEquals(
                response.statusCode(),
                200,
                "DemoBlaze invalid login should return HTTP 200."
        );

        Assert.assertTrue(
                response.asString().contains("User does not exist"),
                "Expected 'User does not exist' in response. "
                        + "Actual response: " + response.asString()
        );
    }

    // =========================================================
    // TEST 7 - VIEW CART FOR AUTHENTICATED USER
    // =========================================================

    @Test(priority = 7)
    public void verifyViewCartForAuthenticatedUser() {

        Assert.assertNotNull(
                authToken,
                "Auth_token should be available from API setup."
        );

        Assert.assertFalse(
                authToken.isEmpty(),
                "Auth_token should not be empty."
        );

        String requestBody = String.format("""
                {
                    "cookie": "%s",
                    "flag": true
                }
                """, authToken);

        Response response =
                given()
                    .contentType(ContentType.JSON)
                    .body(requestBody)

                .when()
                    .post("/viewcart");

        System.out.println("View Cart Response: "
                + response.asString());

        Assert.assertEquals(
                response.statusCode(),
                200,
                "View cart should return HTTP 200."
        );
    }
}