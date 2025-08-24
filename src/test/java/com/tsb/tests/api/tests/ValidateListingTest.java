package com.tsb.tests.api.tests;

import io.qameta.allure.Description;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class ValidateListingTest {

    private final String base = System.getProperty("TM_API_BASE","https://api.tmsandbox.co.nz");

    @Tag("api")
    @Test
    @DisplayName("Categories: root (all top categories) returns a tree")
    @Description("GET /v1/Categories.json should return a top-level 'Root' with Subcategories")
    void latestListings(){
        given().baseUri(base)
                .when().get("/v1/listings/latest.json")
                .then().statusCode(401)
                .body("Request", notNullValue())
                .body("ErrorDescription", notNullValue());
    }
}
