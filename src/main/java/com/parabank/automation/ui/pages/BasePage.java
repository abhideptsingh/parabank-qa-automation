package com.parabank.automation.ui.pages;

import com.parabank.automation.driver.DriverManager;
import com.parabank.automation.waits.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public abstract class BasePage {

    protected final WebDriver driver;
    protected final WaitUtils wait;

    protected BasePage() {
        this.driver = DriverManager.getDriver();
        this.wait = new WaitUtils(driver);
    }

    protected void click(By locator) {
        wait.clickable(locator).click();
    }

    protected void type(By locator, String value) {
        WebElement element = wait.visible(locator);
        element.clear();
        element.sendKeys(value);
    }

    protected String textOf(By locator) {
        return wait.visible(locator).getText().trim();
    }

    protected boolean isVisible(By locator) {
        return wait.visible(locator).isDisplayed();
    }
}
