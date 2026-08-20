package com.parabank.automation.tests;

import com.parabank.automation.ui.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class InvalidLoginTest extends BaseTest {

    @Test
    public void shouldShowErrorForInvalidCredentials() {
        LoginPage loginPage = new LoginPage();
        loginPage.login("invalid_user_" + System.currentTimeMillis(), "WrongPass!");

        Assert.assertEquals(loginPage.errorTitle(), "Error!");
        Assert.assertEquals(loginPage.errorMessage(), "The username and password could not be verified.");
        Assert.assertTrue(loginPage.isDisplayed(), "Login panel should remain after a failed login");
        Assert.assertEquals(loginPage.leftPanelHeading(), "Customer Login");
    }
}
