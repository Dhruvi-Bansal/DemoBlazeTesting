package com.demoblaze.api;

import static io.restassured.RestAssured.given;

import java.util.UUID;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class DemoBlazeApiE2ETest extends BaseApiTest {

    @Test
    public void signupLoginAddToCartAndVerifyCart() {

        // =====================================================
        // TEST DATA
        // =====================================================

        String username = "e2e_api_" +
                UUID.randomUUID()
                        .toString()
                        .replace("-", "")
                        .substring(0, 10);

        String password = "ApiE2E@123";

        int productId = 1;

        System.out.println("========================================");
        System.out.println("E2E API TEST");
        System.out.println("Username: " + username);
        System.out.println("Password: " + password);
        System.out.println("Product ID: " + productId);
        System.out.println("========================================");

        // =====================================================
        // 1. SIGNUP
        // =====================================================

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

        System.out.println("Signup Status: "
                + signupResponse.statusCode());

        System.out.println("Signup Response: "
                + signupResponse.asString());

        Assert.assertEquals(
                signupResponse.statusCode(),
                200,
                "Signup should return HTTP 200. Response: "
                        + signupResponse.asString()
        );

        // =====================================================
        // 2. LOGIN
        // =====================================================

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

        System.out.println("Login Status: "
                + loginResponse.statusCode());

        System.out.println("Login Response: "
                + loginResponse.asString());

        Assert.assertEquals(
                loginResponse.statusCode(),
                200,
                "Login should return HTTP 200."
        );

        // =====================================================
        // 3. EXTRACT AUTH TOKEN
        // =====================================================

        String loginBodyResponse = loginResponse.asString();

        Assert.assertTrue(
                loginBodyResponse.contains("Auth_token:"),
                "Login response should contain Auth_token. Response: "
                        + loginBodyResponse
        );

        String authToken = loginBodyResponse
                .replace("\"", "")
                .replace("Auth_token:", "")
                .trim();

        Assert.assertNotNull(
                authToken,
                "Auth_token should not be null."
        );

        Assert.assertFalse(
                authToken.isEmpty(),
                "Auth_token should not be empty."
        );

        System.out.println("Auth Token: " + authToken);

        // =====================================================
        // 4. VALIDATE AUTH TOKEN
        // =====================================================

        String checkBody = String.format("""
                {
                    "token": "%s"
                }
                """, authToken);

        Response checkResponse =
                given()
                    .contentType(ContentType.JSON)
                    .body(checkBody)
                .when()
                    .post("/check");

        System.out.println("Check Status: "
                + checkResponse.statusCode());

        System.out.println("Check Response: "
                + checkResponse.asString());

        Assert.assertEquals(
                checkResponse.statusCode(),
                200,
                "Token validation should return HTTP 200."
        );

        // =====================================================
        // 5. ADD PRODUCT TO CART
        // =====================================================

        String cartItemId = UUID.randomUUID().toString();

        String addToCartBody = String.format("""
                {
                    "id": "%s",
                    "cookie": "%s",
                    "prod_id": %d,
                    "flag": true
                }
                """,
                cartItemId,
                authToken,
                productId
        );

        System.out.println("Add To Cart Request:");
        System.out.println(addToCartBody);

        Response addToCartResponse =
                given()
                    .contentType(ContentType.JSON)
                    .body(addToCartBody)
                .when()
                    .post("/addtocart");

        System.out.println("Add To Cart Status: "
                + addToCartResponse.statusCode());

        System.out.println("Add To Cart Response: "
                + addToCartResponse.asString());

        Assert.assertEquals(
                addToCartResponse.statusCode(),
                200,
                "Add to cart should return HTTP 200. Response: "
                        + addToCartResponse.asString()
        );

        // =====================================================
        // 6. VERIFY CART
        // =====================================================

        String viewCartBody = String.format("""
                {
                    "cookie": "%s",
                    "flag": true
                }
                """, authToken);

        boolean productFound = false;

        // Give DemoBlaze a few attempts to persist the cart item.
        for (int attempt = 1; attempt <= 3; attempt++) {

            System.out.println(
                    "Checking cart - Attempt " + attempt
            );

            Response viewCartResponse =
                    given()
                        .contentType(ContentType.JSON)
                        .body(viewCartBody)
                    .when()
                        .post("/viewcart");

            System.out.println(
                    "View Cart Status: "
                            + viewCartResponse.statusCode()
            );

            System.out.println(
                    "View Cart Response: "
                            + viewCartResponse.asString()
            );

            Assert.assertEquals(
                    viewCartResponse.statusCode(),
                    200,
                    "View cart should return HTTP 200."
            );

            String responseBody = viewCartResponse.asString();

            if (responseBody.contains("\"prod_id\":" + productId)) {
                productFound = true;
                break;
            }

            // Wait before trying again
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                Assert.fail("Cart verification was interrupted.");
            }
        }

        // =====================================================
        // FINAL ASSERTION
        // =====================================================

        Assert.assertTrue(
                productFound,
                "Product ID " + productId
                        + " was not found in the cart after 3 attempts."
        );

        System.out.println("========================================");
        System.out.println("E2E API TEST PASSED");
        System.out.println(
                "Signup -> Login -> Validate Token -> "
                + "Add To Cart -> Verify Cart"
        );
        System.out.println("========================================");
    }
}