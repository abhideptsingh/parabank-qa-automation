package com.parabank.automation.ui.pages;

import org.openqa.selenium.By;

public class AccountsOverviewPage extends BasePage {

    private static final By TITLE = By.cssSelector("#showOverview h1.title");

    public AccountsOverviewPage() {
        wait.visible(TITLE);
    }

    public String title() {
        return textOf(TITLE);
    }
}
