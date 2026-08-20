package com.parabank.automation.api.services;

import com.parabank.automation.api.client.RestClient;
import com.parabank.automation.api.dto.Customer;
import io.restassured.RestAssured;

public class CustomerApi {

    public Customer login(String username, String password) {
        return RestAssured.given()
                .spec(RestClient.spec())
                .pathParam("username", username)
                .pathParam("password", password)
                .when()
                .get("/login/{username}/{password}")
                .then()
                .statusCode(200)
                .extract()
                .as(Customer.class);
    }
}
