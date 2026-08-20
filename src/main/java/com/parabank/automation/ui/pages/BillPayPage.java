package com.parabank.automation.ui.pages;

import org.openqa.selenium.By;

public class BillPayPage extends BasePage {

    private static final By FORM = By.id("billpayForm");
    private static final By TITLE = By.cssSelector("#billpayForm h1.title");
    private static final By PAYEE_NAME = By.name("payee.name");
    private static final By STREET = By.name("payee.address.street");
    private static final By CITY = By.name("payee.address.city");
    private static final By STATE = By.name("payee.address.state");
    private static final By ZIP_CODE = By.name("payee.address.zipCode");
    private static final By PHONE = By.name("payee.phoneNumber");
    private static final By PAYEE_ACCOUNT = By.name("payee.accountNumber");
    private static final By VERIFY_ACCOUNT = By.name("verifyAccount");
    private static final By AMOUNT = By.name("amount");
    private static final By FROM_ACCOUNT = By.cssSelector("#billpayForm select[name='fromAccountId']");
    private static final By FROM_ACCOUNT_OPTIONS = By.cssSelector("#billpayForm select[name='fromAccountId'] option");
    private static final By SEND_PAYMENT =
            By.cssSelector("#billpayForm input[type='button'][value='Send Payment']");
    private static final By RESULT = By.id("billpayResult");
    private static final By RESULT_TITLE = By.cssSelector("#billpayResult h1.title");
    private static final By RESULT_PAYEE_NAME = By.id("payeeName");
    private static final By RESULT_AMOUNT = By.cssSelector("#billpayResult #amount");
    private static final By RESULT_FROM_ACCOUNT = By.cssSelector("#billpayResult #fromAccountId");
    private static final By RESULT_DETAILS = By.cssSelector("#billpayResult p");

    public BillPayPage() {
        wait.visible(FORM);
        wait.numberOfElementsMoreThan(FROM_ACCOUNT_OPTIONS, 0);
    }

    public String title() {
        return textOf(TITLE);
    }

    public void sendPayment(
            String payeeName,
            String street,
            String city,
            String state,
            String zipCode,
            String phone,
            String payeeAccountNumber,
            String amount,
            String fromAccountId) {
        type(PAYEE_NAME, payeeName);
        type(STREET, street);
        type(CITY, city);
        type(STATE, state);
        type(ZIP_CODE, zipCode);
        type(PHONE, phone);
        type(PAYEE_ACCOUNT, payeeAccountNumber);
        type(VERIFY_ACCOUNT, payeeAccountNumber);
        type(AMOUNT, amount);
        selectByVisibleText(FROM_ACCOUNT, fromAccountId);
        click(SEND_PAYMENT);
        wait.visible(RESULT);
        wait.nonEmptyText(RESULT_PAYEE_NAME);
    }

    public String confirmationTitle() {
        return textOf(RESULT_TITLE);
    }

    public String confirmationPayeeName() {
        return wait.nonEmptyText(RESULT_PAYEE_NAME);
    }

    public String confirmationAmount() {
        return wait.nonEmptyText(RESULT_AMOUNT);
    }

    public String confirmationFromAccount() {
        return wait.nonEmptyText(RESULT_FROM_ACCOUNT);
    }

    public String confirmationDetails() {
        return textOf(RESULT_DETAILS);
    }
}
