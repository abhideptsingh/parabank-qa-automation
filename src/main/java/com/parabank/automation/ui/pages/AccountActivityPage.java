package com.parabank.automation.ui.pages;

import org.openqa.selenium.By;

public class AccountActivityPage extends BasePage {

    private static final By ACCOUNT_DETAILS = By.id("accountDetails");
    private static final By DETAILS_TITLE = By.cssSelector("#accountDetails h1.title");
    private static final By ACTIVITY_TITLE = By.cssSelector("#accountActivity h1.title");
    private static final By ACCOUNT_ID = By.id("accountId");
    private static final By ACCOUNT_TYPE = By.id("accountType");
    private static final By BALANCE = By.id("balance");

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
}
