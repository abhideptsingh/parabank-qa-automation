package com.parabank.automation.tests;

import com.parabank.automation.ui.components.AccountServicesMenu;
import com.parabank.automation.ui.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LogoutTest extends BaseTest {

    @Test
    public void shouldReturnToLoginPageAfterLogout() {
        RegisteredCustomer customer = registerUniqueCustomer();

        AccountServicesMenu accountServices = new AccountServicesMenu();
        Assert.assertTrue(accountServices.isDisplayed(), "Authenticated Account Services was not shown");
        Assert.assertTrue(accountServices.welcomeText().contains(customer.firstName() + " " + customer.lastName()));

        LoginPage loginPage = accountServices.logOut();

        Assert.assertTrue(loginPage.isDisplayed(), "Login panel was not shown after logout");
        Assert.assertEquals(loginPage.leftPanelHeading(), "Customer Login");
        Assert.assertTrue(loginPage.isOnHomePage(), "Logout did not return to the home/login page");
    }
}
