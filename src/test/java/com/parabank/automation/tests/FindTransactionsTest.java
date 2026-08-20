package com.parabank.automation.tests;

import com.parabank.automation.ui.components.AccountServicesMenu;
import com.parabank.automation.ui.pages.AccountActivityPage;
import com.parabank.automation.ui.pages.AccountsOverviewPage;
import com.parabank.automation.ui.pages.FindTransactionsPage;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class FindTransactionsTest extends BaseTest {

    private static final String INVALID_CALENDAR_DATE = "13-40-2026";
    private static final String NEGATIVE_TRANSACTION_ID = "-15475";

    @Test
    public void shouldFindExistingTransactionById() {
        ExistingTransaction existing = captureExistingTransaction();

        FindTransactionsPage findTransactionsPage = new AccountServicesMenu().openFindTransactions();
        Assert.assertEquals(findTransactionsPage.title(), "Find Transactions");
        findTransactionsPage.selectAccount(existing.accountId());
        findTransactionsPage.findByTransactionId(existing.transactionId());

        Assert.assertEquals(findTransactionsPage.resultsTitle(), "Transaction Results");
        Assert.assertTrue(findTransactionsPage.resultCount() > 0, "No transaction rows were shown for a valid transaction ID");
        Assert.assertTrue(
                findTransactionsPage.resultsContainTransactionId(existing.transactionId()),
                "Results did not include transaction ID " + existing.transactionId());
    }

    @Test
    public void shouldFindExistingTransactionByAmount() {
        ExistingTransaction existing = captureExistingTransaction();
        String amountToSearch = existing.displayedAmount().replace("$", "").replace("-", "");

        FindTransactionsPage findTransactionsPage = new AccountServicesMenu().openFindTransactions();
        findTransactionsPage.selectAccount(existing.accountId());
        findTransactionsPage.findByAmount(amountToSearch);

        Assert.assertEquals(findTransactionsPage.resultsTitle(), "Transaction Results");
        Assert.assertTrue(findTransactionsPage.resultCount() > 0, "No transaction rows were shown for a valid amount");
        Assert.assertTrue(
                findTransactionsPage.resultsContainAmount(existing.displayedAmount()),
                "Results did not include amount " + existing.displayedAmount());
    }

    @Test(description = "KNOWN DEFECT: an invalid calendar date (impossible month/day) is accepted and yields a blank result instead of a validation error")
    public void shouldDocumentInvalidCalendarDateDefect() {
        String accountId = registerAccountWithBillPayment();

        FindTransactionsPage findTransactionsPage = new AccountServicesMenu().openFindTransactions();
        findTransactionsPage.selectAccount(accountId);
        findTransactionsPage.findByDate(INVALID_CALENDAR_DATE);

        Reporter.log(
                "KNOWN DEFECT: Find Transactions accepted invalid calendar date "
                        + INVALID_CALENDAR_DATE
                        + " (format MM-DD-YYYY only) and returned a blank result instead of rejecting the impossible month/day.",
                true);

        Assert.assertTrue(
                findTransactionsPage.transactionDateError().isBlank(),
                "KNOWN DEFECT still present only if no date validation error is shown; unexpected error text: "
                        + findTransactionsPage.transactionDateError());
        Assert.assertFalse(
                findTransactionsPage.isErrorDisplayed(),
                "Unexpected Error! page was shown for an invalid calendar date");
        Assert.assertTrue(
                findTransactionsPage.isResultDisplayed(),
                "KNOWN DEFECT: invalid calendar date was accepted and Transaction Results were shown");
        Assert.assertEquals(
                findTransactionsPage.resultCount(),
                0,
                "KNOWN DEFECT: invalid calendar date produced a blank transaction result");
    }

    @Test(description = "KNOWN DEFECT: a negative transaction ID is accepted and yields a blank result instead of being rejected")
    public void shouldDocumentNegativeTransactionIdDefect() {
        String accountId = registerAccountWithBillPayment();

        FindTransactionsPage findTransactionsPage = new AccountServicesMenu().openFindTransactions();
        findTransactionsPage.selectAccount(accountId);
        findTransactionsPage.findByTransactionId(NEGATIVE_TRANSACTION_ID);

        Reporter.log(
                "KNOWN DEFECT: Find Transactions accepted negative transaction ID "
                        + NEGATIVE_TRANSACTION_ID
                        + " and returned a blank result instead of rejecting it.",
                true);

        Assert.assertTrue(
                findTransactionsPage.transactionIdError().isBlank(),
                "KNOWN DEFECT still present only if no transaction ID validation error is shown; unexpected error text: "
                        + findTransactionsPage.transactionIdError());
        Assert.assertFalse(
                findTransactionsPage.isErrorDisplayed(),
                "Unexpected Error! page was shown for a negative transaction ID");
        Assert.assertTrue(
                findTransactionsPage.isResultDisplayed(),
                "KNOWN DEFECT: negative transaction ID was accepted and Transaction Results were shown");
        Assert.assertEquals(
                findTransactionsPage.resultCount(),
                0,
                "KNOWN DEFECT: negative transaction ID produced a blank transaction result");
    }

    private ExistingTransaction captureExistingTransaction() {
        registerUniqueCustomer();
        AccountServicesMenu accountServices = new AccountServicesMenu();
        AccountsOverviewPage overviewPage = accountServices.openAccountsOverview();
        String accountId = overviewPage.firstAccountId();

        accountServices.openBillPay().sendPayment(
                "Oak Street Utilities",
                "500 Harbor Lane",
                "Riverton",
                "NE",
                "68001",
                "4025550199",
                "77889900",
                "20",
                accountId);

        overviewPage = accountServices.openAccountsOverview();
        AccountActivityPage activityPage = overviewPage.openFirstAccount();
        String transactionId = activityPage.firstTransactionId();
        String displayedAmount = activityPage.firstTransactionAmount();
        Assert.assertFalse(transactionId.isBlank(), "Could not read a transaction ID from Account Activity");
        Assert.assertFalse(displayedAmount.isBlank(), "Could not read a transaction amount from Account Activity");
        return new ExistingTransaction(accountId, transactionId, displayedAmount);
    }

    private String registerAccountWithBillPayment() {
        registerUniqueCustomer();
        AccountServicesMenu accountServices = new AccountServicesMenu();
        String accountId = accountServices.openAccountsOverview().firstAccountId();
        accountServices.openBillPay().sendPayment(
                "Oak Street Utilities",
                "500 Harbor Lane",
                "Riverton",
                "NE",
                "68001",
                "4025550199",
                "77889900",
                "20",
                accountId);
        return accountId;
    }

    private record ExistingTransaction(String accountId, String transactionId, String displayedAmount) {
    }
}
