package com.parabank.automation.ui.pages;

import org.openqa.selenium.By;

public class OpenNewAccountPage extends BasePage {

    private static final By FORM = By.id("openAccountForm");
    private static final By ACCOUNT_TYPE = By.id("type");
    private static final By FROM_ACCOUNT = By.id("fromAccountId");
    private static final By FROM_ACCOUNT_OPTIONS = By.cssSelector("#fromAccountId option");
    private static final By OPEN_ACCOUNT_BUTTON =
            By.cssSelector("#openAccountForm input[type='button'][value='Open New Account']");
    private static final By RESULT = By.id("openAccountResult");
    private static final By RESULT_TITLE = By.cssSelector("#openAccountResult h1.title");
    private static final By RESULT_MESSAGE = By.cssSelector("#openAccountResult p");
    private static final By NEW_ACCOUNT_ID = By.id("newAccountId");

    public OpenNewAccountPage() {
        wait.visible(FORM);
        wait.numberOfElementsMoreThan(FROM_ACCOUNT_OPTIONS, 0);
    }

    public void openAccount(String accountType) {
        selectByVisibleText(ACCOUNT_TYPE, accountType);
        selectByIndex(FROM_ACCOUNT, 0);
        click(OPEN_ACCOUNT_BUTTON);
        wait.visible(RESULT);
        wait.visible(NEW_ACCOUNT_ID);
    }

    public String confirmationTitle() {
        return textOf(RESULT_TITLE);
    }

    public String confirmationMessage() {
        return textOf(RESULT_MESSAGE);
    }

    public String newAccountId() {
        return textOf(NEW_ACCOUNT_ID);
    }
}
