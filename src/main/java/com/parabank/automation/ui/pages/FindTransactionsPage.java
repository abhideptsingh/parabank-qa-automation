package com.parabank.automation.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.stream.Stream;

public class FindTransactionsPage extends BasePage {

    private static final By FORM_CONTAINER = By.id("formContainer");
    private static final By TITLE = By.cssSelector("#formContainer h1.title");
    private static final By ACCOUNT_ID = By.id("accountId");
    private static final By ACCOUNT_OPTIONS = By.cssSelector("#accountId option");
    private static final By TRANSACTION_ID = By.id("transactionId");
    private static final By FIND_BY_ID = By.id("findById");
    private static final By TRANSACTION_DATE = By.id("transactionDate");
    private static final By FIND_BY_DATE = By.id("findByDate");
    private static final By AMOUNT = By.id("amount");
    private static final By FIND_BY_AMOUNT = By.id("findByAmount");
    private static final By TRANSACTION_ID_ERROR = By.id("transactionIdError");
    private static final By TRANSACTION_DATE_ERROR = By.id("transactionDateError");
    private static final By RESULT_CONTAINER = By.id("resultContainer");
    private static final By RESULT_TITLE = By.cssSelector("#resultContainer h1.title");
    private static final By RESULT_ROWS = By.cssSelector("#transactionBody tr");
    private static final By RESULT_LINKS = By.cssSelector("#transactionBody tr td a");
    private static final By RESULT_DEBITS = By.cssSelector("#transactionBody tr td:nth-child(3)");
    private static final By RESULT_CREDITS = By.cssSelector("#transactionBody tr td:nth-child(4)");
    private static final By ERROR_CONTAINER = By.id("errorContainer");

    public FindTransactionsPage() {
        wait.visible(FORM_CONTAINER);
        wait.numberOfElementsMoreThan(ACCOUNT_OPTIONS, 0);
    }

    public String title() {
        return textOf(TITLE);
    }

    public void selectAccount(String accountId) {
        selectByVisibleText(ACCOUNT_ID, accountId);
    }

    public void findByTransactionId(String transactionId) {
        type(TRANSACTION_ID, transactionId);
        click(FIND_BY_ID);
        waitForSearchOutcome();
    }

    public void findByDate(String date) {
        type(TRANSACTION_DATE, date);
        click(FIND_BY_DATE);
        waitForSearchOutcome();
    }

    public void findByAmount(String amount) {
        type(AMOUNT, amount);
        click(FIND_BY_AMOUNT);
        waitForSearchOutcome();
    }

    public String resultsTitle() {
        return textOf(RESULT_TITLE);
    }

    public boolean isResultDisplayed() {
        return isCurrentlyDisplayed(RESULT_CONTAINER);
    }

    public boolean isErrorDisplayed() {
        return isCurrentlyDisplayed(ERROR_CONTAINER);
    }

    public int resultCount() {
        return visibleCount(RESULT_ROWS);
    }

    public boolean resultsContainTransactionId(String transactionId) {
        wait.numberOfElementsMoreThan(RESULT_LINKS, 0);
        return driver.findElements(RESULT_LINKS).stream()
                .map(link -> link.getAttribute("href"))
                .anyMatch(href -> href != null && href.contains("id=" + transactionId));
    }

    public boolean resultsContainAmount(String displayedAmount) {
        wait.numberOfElementsMoreThan(RESULT_ROWS, 0);
        return amountCells().stream().anyMatch(amount -> amount.equals(displayedAmount));
    }

    public String transactionIdError() {
        return textOrEmpty(TRANSACTION_ID_ERROR);
    }

    public String transactionDateError() {
        return textOrEmpty(TRANSACTION_DATE_ERROR);
    }

    private void waitForSearchOutcome() {
        wait.visibleEither(RESULT_CONTAINER, ERROR_CONTAINER);
    }

    private List<String> amountCells() {
        Stream<String> debits = driver.findElements(RESULT_DEBITS).stream()
                .map(WebElement::getText)
                .map(String::trim);
        Stream<String> credits = driver.findElements(RESULT_CREDITS).stream()
                .map(WebElement::getText)
                .map(String::trim);
        return Stream.concat(debits, credits)
                .filter(text -> !text.isBlank())
                .toList();
    }

    private String textOrEmpty(By locator) {
        List<WebElement> elements = driver.findElements(locator);
        if (elements.isEmpty()) {
            return "";
        }
        String text = elements.get(0).getText();
        return text == null ? "" : text.trim();
    }
}
