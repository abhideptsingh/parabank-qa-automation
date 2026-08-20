package com.parabank.automation.tests;

import com.parabank.automation.api.dto.Account;
import com.parabank.automation.api.dto.Customer;
import com.parabank.automation.api.services.AccountApi;
import com.parabank.automation.api.services.CustomerApi;
import com.parabank.automation.ui.components.AccountServicesMenu;
import com.parabank.automation.ui.pages.AccountsOverviewPage;
import com.parabank.automation.ui.pages.LoginPage;
import com.parabank.automation.ui.pages.OpenNewAccountPage;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.math.BigDecimal;
import java.util.List;

public class OpenNewAccountTest extends BaseTest {

    private static final String SAVINGS = "SAVINGS";
    private static final BigDecimal MINIMUM_OPENING_DEPOSIT = new BigDecimal("100.00");

    private final CustomerApi customerApi = new CustomerApi();
    private final AccountApi accountApi = new AccountApi();

    @Test
    public void shouldOpenNewSavingsAccountAndValidateViaApi() {
        String username = "auto" + System.currentTimeMillis();
        String password = "Passw0rd!";

        new LoginPage().openRegisterPage().register(
                "Avery",
                "Harlan",
                "1420 Maple Ridge Ave",
                "Springfield",
                "IL",
                "62704",
                "2175550142",
                "001-01-0001",
                username,
                password);

        AccountServicesMenu accountServices = new AccountServicesMenu();
        AccountsOverviewPage overviewPage = accountServices.openAccountsOverview();
        Assert.assertEquals(overviewPage.title(), "Accounts Overview");

        OpenNewAccountPage openNewAccountPage = accountServices.openNewAccount();
        openNewAccountPage.openAccount(SAVINGS);

        Assert.assertEquals(openNewAccountPage.confirmationTitle(), "Account Opened!");
        Assert.assertTrue(
                openNewAccountPage.confirmationMessage().contains("Congratulations, your account is now open."),
                "Open-account confirmation message was not shown");

        String newAccountIdText = openNewAccountPage.newAccountId();
        Assert.assertFalse(newAccountIdText.isBlank(), "New account ID was not shown on the confirmation page");
        int newAccountId = Integer.parseInt(newAccountIdText);

        Customer customer = customerApi.login(username, password);
        List<Account> accounts = accountApi.getCustomerAccounts(customer.getId());
        Assert.assertTrue(
                accounts.stream().anyMatch(account -> account.getId() == newAccountId),
                "Customer accounts API did not include new account ID " + newAccountId);

        Account created = accountApi.getAccount(newAccountId);
        Assert.assertEquals(created.getId(), newAccountId);
        Assert.assertEquals(created.getCustomerId(), customer.getId());
        Assert.assertEquals(created.getType(), SAVINGS);
        Assert.assertEquals(created.getBalance().compareTo(MINIMUM_OPENING_DEPOSIT), 0,
                "Expected new account balance to be the $100.00 opening deposit, but was " + created.getBalance());
    }
}
