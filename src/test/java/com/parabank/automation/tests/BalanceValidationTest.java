package com.parabank.automation.tests;

import com.parabank.automation.ui.components.AccountServicesMenu;
import com.parabank.automation.ui.pages.AccountsOverviewPage;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.math.BigDecimal;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class BalanceValidationTest extends BaseTest {

    private static final Pattern DISPLAYED_BALANCE = Pattern.compile("^(-?)\\$(\\d+\\.\\d{2})$");

    @Test
    public void shouldDisplayAValidNumericAccountBalance() {
        registerUniqueCustomer();

        AccountsOverviewPage overviewPage = new AccountServicesMenu().openAccountsOverview();
        String displayedBalance = overviewPage.firstAccountBalance();

        Matcher matcher = DISPLAYED_BALANCE.matcher(displayedBalance);
        Assert.assertTrue(matcher.matches(), "Balance was not a numeric currency value: " + displayedBalance);

        BigDecimal amount = new BigDecimal(matcher.group(2));
        if ("-".equals(matcher.group(1))) {
            amount = amount.negate();
        }
        Assert.assertNotNull(amount, "Could not parse the displayed balance: " + displayedBalance);
    }
}
