package com.parabank.automation.tests;

import com.parabank.automation.ui.components.AccountServicesMenu;
import com.parabank.automation.ui.pages.AccountsOverviewPage;
import com.parabank.automation.ui.pages.BillPayPage;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.math.BigDecimal;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class BillPayTest extends BaseTest {

    private static final String PAYMENT_AMOUNT = "20";
    private static final Pattern DISPLAYED_BALANCE = Pattern.compile("^(-?)\\$(\\d+\\.\\d{2})$");

    @Test
    public void shouldCompleteBillPaymentWithConfirmationDetails() {
        registerUniqueCustomer();
        AccountServicesMenu accountServices = new AccountServicesMenu();

        AccountsOverviewPage overviewPage = accountServices.openAccountsOverview();
        String fromAccountId = overviewPage.firstAccountId();
        BigDecimal sourceBalance = parseBalance(overviewPage.firstAccountBalance());
        BigDecimal paymentAmount = new BigDecimal("20.00");
        Assert.assertTrue(
                sourceBalance.compareTo(paymentAmount) >= 0,
                "Source account displayed balance is too low to pay " + paymentAmount);

        String payeeName = "Oak Street Utilities";
        BillPayPage billPayPage = accountServices.openBillPay();
        Assert.assertEquals(billPayPage.title(), "Bill Payment Service");

        billPayPage.sendPayment(
                payeeName,
                "500 Harbor Lane",
                "Riverton",
                "NE",
                "68001",
                "4025550199",
                "77889900",
                PAYMENT_AMOUNT,
                fromAccountId);

        Assert.assertEquals(billPayPage.confirmationTitle(), "Bill Payment Complete");
        Assert.assertEquals(billPayPage.confirmationPayeeName(), payeeName);
        Assert.assertEquals(billPayPage.confirmationAmount(), "$20.00");
        Assert.assertEquals(billPayPage.confirmationFromAccount(), fromAccountId);
        Assert.assertTrue(
                billPayPage.confirmationDetails().contains(
                        "Bill Payment to " + payeeName + " in the amount of $20.00 from account "
                                + fromAccountId + " was successful."),
                "Bill Pay confirmation details were not shown: " + billPayPage.confirmationDetails());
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
