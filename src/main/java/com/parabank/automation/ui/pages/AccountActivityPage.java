package com.parabank.automation.ui.pages;

import org.openqa.selenium.By;

public class AccountActivityPage extends BasePage {

    private static final By ACCOUNT_DETAILS = By.id("accountDetails");
    private static final By DETAILS_TITLE = By.cssSelector("#accountDetails h1.title");
    private static final By ACTIVITY_TITLE = By.cssSelector("#accountActivity h1.title");
    private static final By ACCOUNT_ID = By.id("accountId");
    private static final By ACCOUNT_TYPE = By.id("accountType");
    private static final By BALANCE = By.id("balance");
    private static final By TRANSACTION_LINKS = By.cssSelector("#transactionTable tbody tr td a");
    private static final By FIRST_DEBIT = By.cssSelector("#transactionTable tbody tr:first-child td:nth-child(3)");
    private static final By FIRST_CREDIT = By.cssSelector("#transactionTable tbody tr:first-child td:nth-child(4)");

    public AccountActivityPage() {
        wait.visible(ACCOUNT_DETAILS);
        wait.nonEmptyText(ACCOUNT_ID);
    }

    public String detailsTitle() {
        return textOf(DETAILS_TITLE);
    }

    public String activityTitle() {
        return textOf(ACTIVITY_TITLE);
    }

    public String accountId() {
        return wait.nonEmptyText(ACCOUNT_ID);
    }

    public String accountType() {
        return wait.nonEmptyText(ACCOUNT_TYPE);
    }

    public String balance() {
        return wait.nonEmptyText(BALANCE);
    }

    public String firstTransactionId() {
        wait.numberOfElementsMoreThan(TRANSACTION_LINKS, 0);
        String href = attributeOf(TRANSACTION_LINKS, "href");
        int idIndex = href.indexOf("id=");
        if (idIndex < 0) {
            throw new IllegalStateException("Transaction link did not contain an id: " + href);
        }
        return href.substring(idIndex + 3);
    }

    public String firstTransactionAmount() {
        wait.numberOfElementsMoreThan(TRANSACTION_LINKS, 0);
        String credit = textOf(FIRST_CREDIT);
        if (!credit.isBlank()) {
            return credit;
        }
        return textOf(FIRST_DEBIT);
    }
}
