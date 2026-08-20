package com.parabank.automation.api.services;

import com.parabank.automation.api.client.RestClient;
import com.parabank.automation.api.dto.Account;
import io.restassured.RestAssured;

import java.util.Arrays;
import java.util.List;

public class AccountApi {

    public List<Account> getCustomerAccounts(int customerId) {
        Account[] accounts = RestAssured.given()
                .spec(RestClient.spec())
                .pathParam("customerId", customerId)
                .when()
                .get("/customers/{customerId}/accounts")
                .then()
                .statusCode(200)
                .extract()
                .as(Account[].class);
        return Arrays.asList(accounts);
    }

    public Account getAccount(int accountId) {
        return RestAssured.given()
                .spec(RestClient.spec())
                .pathParam("accountId", accountId)
                .when()
                .get("/accounts/{accountId}")
                .then()
                .statusCode(200)
                .extract()
                .as(Account.class);
    }
}
