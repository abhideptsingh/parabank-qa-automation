package com.parabank.automation.ui.pages;

import org.openqa.selenium.By;

public class RegisterPage extends BasePage {

    private static final By CUSTOMER_FORM = By.id("customerForm");
    private static final By FIRST_NAME = By.id("customer.firstName");
    private static final By LAST_NAME = By.id("customer.lastName");
    private static final By STREET = By.id("customer.address.street");
    private static final By CITY = By.id("customer.address.city");
    private static final By STATE = By.id("customer.address.state");
    private static final By ZIP_CODE = By.id("customer.address.zipCode");
    private static final By PHONE = By.id("customer.phoneNumber");
    private static final By SSN = By.id("customer.ssn");
    private static final By USERNAME = By.id("customer.username");
    private static final By PASSWORD = By.id("customer.password");
    private static final By CONFIRM_PASSWORD = By.id("repeatedPassword");
    private static final By REGISTER_BUTTON = By.cssSelector("#customerForm input[type='submit'][value='Register']");
    private static final By RIGHT_PANEL_TITLE = By.cssSelector("#rightPanel h1.title");
    private static final By RIGHT_PANEL_MESSAGE = By.cssSelector("#rightPanel p");

    public RegisterPage() {
        wait.visible(CUSTOMER_FORM);
    }

    public void register(
            String firstName,
            String lastName,
            String street,
            String city,
            String state,
            String zipCode,
            String phone,
            String ssn,
            String username,
            String password) {
        type(FIRST_NAME, firstName);
        type(LAST_NAME, lastName);
        type(STREET, street);
        type(CITY, city);
        type(STATE, state);
        type(ZIP_CODE, zipCode);
        type(PHONE, phone);
        type(SSN, ssn);
        type(USERNAME, username);
        type(PASSWORD, password);
        type(CONFIRM_PASSWORD, password);
        click(REGISTER_BUTTON);
        wait.visible(RIGHT_PANEL_TITLE);
    }

    public String successTitle() {
        return textOf(RIGHT_PANEL_TITLE);
    }

    public String successMessage() {
        return textOf(RIGHT_PANEL_MESSAGE);
    }
}
