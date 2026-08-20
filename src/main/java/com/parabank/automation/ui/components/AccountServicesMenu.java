package com.parabank.automation.ui.components;

import com.parabank.automation.ui.pages.AccountsOverviewPage;
import com.parabank.automation.ui.pages.BasePage;
import com.parabank.automation.ui.pages.BillPayPage;
import com.parabank.automation.ui.pages.FindTransactionsPage;
import com.parabank.automation.ui.pages.LoginPage;
import com.parabank.automation.ui.pages.OpenNewAccountPage;
import com.parabank.automation.ui.pages.TransferFundsPage;
import org.openqa.selenium.By;

public class AccountServicesMenu extends BasePage {

    private static final By WELCOME_TEXT = By.cssSelector("#leftPanel p.smallText");
    private static final By ACCOUNT_SERVICES_HEADING = By.xpath("//div[@id='leftPanel']//h2[normalize-space()='Account Services']");
    private static final By OPEN_NEW_ACCOUNT_LINK = By.linkText("Open New Account");
    private static final By ACCOUNTS_OVERVIEW_LINK = By.linkText("Accounts Overview");
    private static final By TRANSFER_FUNDS_LINK = By.linkText("Transfer Funds");
    private static final By BILL_PAY_LINK = By.linkText("Bill Pay");
    private static final By FIND_TRANSACTIONS_LINK = By.linkText("Find Transactions");
    private static final By LOG_OUT_LINK = By.linkText("Log Out");

    public boolean isDisplayed() {
        return isVisible(ACCOUNT_SERVICES_HEADING);
    }

    public String welcomeText() {
        return textOf(WELCOME_TEXT);
    }

    public AccountsOverviewPage openAccountsOverview() {
        click(ACCOUNTS_OVERVIEW_LINK);
        return new AccountsOverviewPage();
    }

    public OpenNewAccountPage openNewAccount() {
        click(OPEN_NEW_ACCOUNT_LINK);
        return new OpenNewAccountPage();
    }

    public TransferFundsPage openTransferFunds() {
        click(TRANSFER_FUNDS_LINK);
        return new TransferFundsPage();
    }

    public BillPayPage openBillPay() {
        click(BILL_PAY_LINK);
        return new BillPayPage();
    }

    public FindTransactionsPage openFindTransactions() {
        click(FIND_TRANSACTIONS_LINK);
        return new FindTransactionsPage();
    }

    public LoginPage logOut() {
        click(LOG_OUT_LINK);
        return new LoginPage();
    }
}
