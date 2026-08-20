package com.parabank.automation.ui.pages;

import org.openqa.selenium.By;

public class TransferFundsPage extends BasePage {

    private static final By FORM = By.id("showForm");
    private static final By TITLE = By.cssSelector("#showForm h1.title");
    private static final By AMOUNT = By.id("amount");
    private static final By FROM_ACCOUNT = By.id("fromAccountId");
    private static final By TO_ACCOUNT = By.id("toAccountId");
    private static final By FROM_ACCOUNT_OPTIONS = By.cssSelector("#fromAccountId option");
    private static final By TRANSFER_BUTTON = By.cssSelector("#transferForm input[type='submit'][value='Transfer']");
    private static final By RESULT = By.id("showResult");
    private static final By RESULT_TITLE = By.cssSelector("#showResult h1.title");
    private static final By AMOUNT_RESULT = By.id("amountResult");
    private static final By FROM_ACCOUNT_RESULT = By.id("fromAccountIdResult");
    private static final By TO_ACCOUNT_RESULT = By.id("toAccountIdResult");
    private static final By RESULT_DETAILS = By.cssSelector("#showResult p");

    public TransferFundsPage() {
        wait.visible(FORM);
        wait.numberOfElementsMoreThan(FROM_ACCOUNT_OPTIONS, 0);
    }

    public String title() {
        return textOf(TITLE);
    }

    public void transfer(String amount, String fromAccountId, String toAccountId) {
        wait.numberOfElementsMoreThan(FROM_ACCOUNT_OPTIONS, 1);
        type(AMOUNT, amount);
        selectByVisibleText(FROM_ACCOUNT, fromAccountId);
        selectByVisibleText(TO_ACCOUNT, toAccountId);
        click(TRANSFER_BUTTON);
        wait.visible(RESULT);
        wait.nonEmptyText(AMOUNT_RESULT);
    }

    public String confirmationTitle() {
        return textOf(RESULT_TITLE);
    }

    public String transferredAmount() {
        return wait.nonEmptyText(AMOUNT_RESULT);
    }

    public String fromAccountId() {
        return wait.nonEmptyText(FROM_ACCOUNT_RESULT);
    }

    public String toAccountId() {
        return wait.nonEmptyText(TO_ACCOUNT_RESULT);
    }

    public String confirmationDetails() {
        return textOf(RESULT_DETAILS);
    }
}
