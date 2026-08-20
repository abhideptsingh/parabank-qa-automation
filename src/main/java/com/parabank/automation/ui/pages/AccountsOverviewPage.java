package com.parabank.automation.ui.pages;

import org.openqa.selenium.By;

public class AccountsOverviewPage extends BasePage {

    private static final By TITLE = By.cssSelector("#showOverview h1.title");
    private static final By ACCOUNT_LINKS = By.cssSelector("#accountTable tbody tr td a");
    private static final By FIRST_BALANCE = By.cssSelector("#accountTable tbody tr:first-child td:nth-child(2)");

    public AccountsOverviewPage() {
        wait.visible(TITLE);
    }

    public String title() {
        return textOf(TITLE);
    }

    public void waitForAccounts() {
        wait.numberOfElementsMoreThan(ACCOUNT_LINKS, 0);
    }

    public String firstAccountId() {
        waitForAccounts();
        return textOf(ACCOUNT_LINKS);
    }

    public String firstAccountBalance() {
        waitForAccounts();
        return textOf(FIRST_BALANCE);
    }

    public AccountActivityPage openFirstAccount() {
        waitForAccounts();
        click(ACCOUNT_LINKS);
        return new AccountActivityPage();
    }
}
