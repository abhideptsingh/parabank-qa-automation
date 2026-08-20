package com.parabank.automation.ui.pages;

import org.openqa.selenium.By;

public class LoginPage extends BasePage {

    private static final By LOGIN_PANEL = By.id("loginPanel");
    private static final By USERNAME = By.cssSelector("#loginPanel input[name='username']");
    private static final By PASSWORD = By.cssSelector("#loginPanel input[name='password']");
    private static final By LOG_IN_BUTTON = By.cssSelector("#loginPanel input[type='submit'][value='Log In']");
    private static final By REGISTER_LINK = By.cssSelector("#loginPanel a[href^='register.htm']");

    public LoginPage() {
        wait.visible(LOGIN_PANEL);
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
