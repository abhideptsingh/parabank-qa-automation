package com.parabank.automation.tests;

import com.parabank.automation.ui.components.AccountServicesMenu;
import com.parabank.automation.ui.pages.AccountActivityPage;
import com.parabank.automation.ui.pages.AccountsOverviewPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AccountDetailsTest extends BaseTest {

    @Test
    public void shouldOpenAccountDetailsFromAccountsOverview() {
        registerUniqueCustomer();

        AccountsOverviewPage overviewPage = new AccountServicesMenu().openAccountsOverview();
        String selectedAccountId = overviewPage.firstAccountId();

        AccountActivityPage activityPage = overviewPage.openFirstAccount();

        Assert.assertEquals(activityPage.detailsTitle(), "Account Details");
        Assert.assertEquals(activityPage.activityTitle(), "Account Activity");
        Assert.assertEquals(activityPage.accountId(), selectedAccountId);
        Assert.assertFalse(activityPage.accountType().isBlank(), "Account type was not shown");
        Assert.assertFalse(activityPage.balance().isBlank(), "Account balance was not shown on details");
    }
}
