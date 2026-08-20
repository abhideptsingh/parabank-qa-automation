package com.parabank.automation.tests;

import com.parabank.automation.ui.components.AccountServicesMenu;
import com.parabank.automation.ui.pages.AccountsOverviewPage;
import com.parabank.automation.ui.pages.OpenNewAccountPage;
import com.parabank.automation.ui.pages.TransferFundsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.math.BigDecimal;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class TransferFundsTest extends BaseTest {

    private static final String TRANSFER_AMOUNT = "10";
    private static final Pattern DISPLAYED_BALANCE = Pattern.compile("^(-?)\\$(\\d+\\.\\d{2})$");

    @Test
    public void shouldTransferFundsBetweenAccountsAndUpdateBalances() {
        registerUniqueCustomer();
        AccountServicesMenu accountServices = new AccountServicesMenu();

        AccountsOverviewPage overviewPage = accountServices.openAccountsOverview();
        String originalAccountId = overviewPage.firstAccountId();

        OpenNewAccountPage openNewAccountPage = accountServices.openNewAccount();
        openNewAccountPage.openAccount("SAVINGS");
        String newAccountId = openNewAccountPage.newAccountId();
        Assert.assertNotEquals(newAccountId, originalAccountId);

        overviewPage = accountServices.openAccountsOverview();
        BigDecimal originalBalanceBefore = parseBalance(overviewPage.balanceFor(originalAccountId));
        BigDecimal newBalanceBefore = parseBalance(overviewPage.balanceFor(newAccountId));
        BigDecimal transferAmount = new BigDecimal("10.00");

        String sourceAccountId;
        String destinationAccountId;
        BigDecimal sourceBalanceBefore;
        BigDecimal destinationBalanceBefore;
        if (originalBalanceBefore.compareTo(transferAmount) >= 0) {
            sourceAccountId = originalAccountId;
            destinationAccountId = newAccountId;
            sourceBalanceBefore = originalBalanceBefore;
            destinationBalanceBefore = newBalanceBefore;
        } else {
            Assert.assertTrue(
                    newBalanceBefore.compareTo(transferAmount) >= 0,
                    "Neither account has a displayed balance large enough to transfer " + transferAmount);
            sourceAccountId = newAccountId;
            destinationAccountId = originalAccountId;
            sourceBalanceBefore = newBalanceBefore;
            destinationBalanceBefore = originalBalanceBefore;
        }

        TransferFundsPage transferFundsPage = accountServices.openTransferFunds();
        Assert.assertEquals(transferFundsPage.title(), "Transfer Funds");
        transferFundsPage.transfer(TRANSFER_AMOUNT, sourceAccountId, destinationAccountId);

        Assert.assertEquals(transferFundsPage.confirmationTitle(), "Transfer Complete!");
        Assert.assertEquals(transferFundsPage.transferredAmount(), "$10.00");
        Assert.assertEquals(transferFundsPage.fromAccountId(), sourceAccountId);
        Assert.assertEquals(transferFundsPage.toAccountId(), destinationAccountId);
        Assert.assertTrue(
                transferFundsPage.confirmationDetails().contains(
                        "$10.00 has been transferred from account #" + sourceAccountId
                                + " to account #" + destinationAccountId),
                "Transfer confirmation details were not shown: " + transferFundsPage.confirmationDetails());

        overviewPage = accountServices.openAccountsOverview();
        BigDecimal sourceBalanceAfter = parseBalance(overviewPage.balanceFor(sourceAccountId));
        BigDecimal destinationBalanceAfter = parseBalance(overviewPage.balanceFor(destinationAccountId));

        Assert.assertEquals(sourceBalanceAfter.compareTo(sourceBalanceBefore.subtract(transferAmount)), 0,
                "Source balance after transfer was " + sourceBalanceAfter
                        + " but expected " + sourceBalanceBefore.subtract(transferAmount));
        Assert.assertEquals(destinationBalanceAfter.compareTo(destinationBalanceBefore.add(transferAmount)), 0,
                "Destination balance after transfer was " + destinationBalanceAfter
                        + " but expected " + destinationBalanceBefore.add(transferAmount));
    }

    private static BigDecimal parseBalance(String displayedBalance) {
        Matcher matcher = DISPLAYED_BALANCE.matcher(displayedBalance);
        Assert.assertTrue(matcher.matches(), "Balance was not a numeric currency value: " + displayedBalance);
        BigDecimal amount = new BigDecimal(matcher.group(2));
        if ("-".equals(matcher.group(1))) {
            return amount.negate();
        }
        return amount;
    }
}
