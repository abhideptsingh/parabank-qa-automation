package com.parabank.automation.tests;

import com.parabank.automation.ui.components.AccountServicesMenu;
import com.parabank.automation.ui.pages.LoginPage;
import com.parabank.automation.ui.pages.RegisterPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class RegistrationLoginTest extends BaseTest {

    @Test
    public void shouldRegisterNewUserAndLogin() {
        String firstName = "Avery";
        String lastName = "Harlan";
        String username = "auto" + System.currentTimeMillis();
        String password = "Passw0rd!";

        LoginPage loginPage = new LoginPage();
        RegisterPage registerPage = loginPage.openRegisterPage();

        registerPage.register(
                firstName,
                lastName,
                "1420 Maple Ridge Ave",
                "Springfield",
                "IL",
                "62704",
                "2175550142",
                "001-01-0001",
                username,
                password);

        Assert.assertEquals(registerPage.successTitle(), "Welcome " + username);
        Assert.assertTrue(
                registerPage.successMessage().contains("Your account was created successfully. You are now logged in."),
                "Registration success message was not shown");

        AccountServicesMenu accountServices = new AccountServicesMenu();
        Assert.assertTrue(accountServices.isDisplayed(), "Account Services was not shown after registration");
        Assert.assertTrue(accountServices.welcomeText().contains(firstName + " " + lastName));

        loginPage = accountServices.logOut();
        loginPage.login(username, password);

        accountServices = new AccountServicesMenu();
        Assert.assertTrue(accountServices.isDisplayed(), "Account Services was not shown after login");
        Assert.assertTrue(
                accountServices.welcomeText().contains(firstName + " " + lastName),
                "Logged-in welcome text did not include the registered customer name");
    }
}
