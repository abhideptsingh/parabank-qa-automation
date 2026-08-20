package com.parabank.automation.tests;

import com.parabank.automation.ui.components.AccountServicesMenu;
import com.parabank.automation.ui.pages.AccountsOverviewPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AccountsOverviewTest extends BaseTest {

    @Test
    public void shouldDisplayAccountsOverviewWithAccountInformation() {
        registerUniqueCustomer();

        AccountsOverviewPage overviewPage = new AccountServicesMenu().openAccountsOverview();
        overviewPage.waitForAccounts();

        Assert.assertEquals(overviewPage.title(), "Accounts Overview");
        Assert.assertFalse(overviewPage.firstAccountId().isBlank(), "No account ID was shown on Accounts Overview");
        Assert.assertFalse(overviewPage.firstAccountBalance().isBlank(), "No account balance was shown on Accounts Overview");
    }
}
