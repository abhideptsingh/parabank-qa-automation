package com.parabank.automation.ui.components;

import com.parabank.automation.ui.pages.BasePage;
import com.parabank.automation.ui.pages.LoginPage;
import org.openqa.selenium.By;

public class AccountServicesMenu extends BasePage {

    private static final By WELCOME_TEXT = By.cssSelector("#leftPanel p.smallText");
    private static final By ACCOUNT_SERVICES_HEADING = By.xpath("//div[@id='leftPanel']//h2[normalize-space()='Account Services']");
    private static final By LOG_OUT_LINK = By.linkText("Log Out");

    public boolean isDisplayed() {
        return isVisible(ACCOUNT_SERVICES_HEADING);
    }

    public String welcomeText() {
        return textOf(WELCOME_TEXT);
    }

    public LoginPage logOut() {
        click(LOG_OUT_LINK);
        return new LoginPage();
    }
}
