package com.parabank.automation.ui.pages;

import org.openqa.selenium.By;

public class LoginPage extends BasePage {

    private static final By LOGIN_PANEL = By.id("loginPanel");
    private static final By USERNAME = By.cssSelector("#loginPanel input[name='username']");
    private static final By PASSWORD = By.cssSelector("#loginPanel input[name='password']");
    private static final By LOG_IN_BUTTON = By.cssSelector("#loginPanel input[type='submit'][value='Log In']");
    private static final By REGISTER_LINK = By.cssSelector("#loginPanel a[href^='register.htm']");
    private static final By LEFT_PANEL_HEADING = By.cssSelector("#leftPanel h2");
    private static final By ERROR_TITLE = By.cssSelector("#rightPanel h1.title");
    private static final By ERROR_MESSAGE = By.cssSelector("#rightPanel p.error");

    public LoginPage() {
        wait.visible(LOGIN_PANEL);
    }

    public boolean isDisplayed() {
        return isVisible(LOGIN_PANEL);
    }

    public String leftPanelHeading() {
        return textOf(LEFT_PANEL_HEADING);
    }

    public String errorTitle() {
        return textOf(ERROR_TITLE);
    }

    public String errorMessage() {
        return textOf(ERROR_MESSAGE);
    }

    public boolean isOnHomePage() {
        return wait.urlContains("index.htm");
    }

    public RegisterPage openRegisterPage() {
        click(REGISTER_LINK);
        return new RegisterPage();
    }

    public void login(String username, String password) {
        type(USERNAME, username);
        type(PASSWORD, password);
        click(LOG_IN_BUTTON);
    }
}
