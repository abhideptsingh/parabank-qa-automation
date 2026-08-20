package com.parabank.automation.ui.pages;

import com.parabank.automation.driver.DriverManager;
import com.parabank.automation.waits.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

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

    protected void selectByVisibleText(By locator, String text) {
        new Select(wait.visible(locator)).selectByVisibleText(text);
    }

    protected void selectByIndex(By locator, int index) {
        new Select(wait.visible(locator)).selectByIndex(index);
    }

    protected String attributeOf(By locator, String attributeName) {
        return wait.visible(locator).getAttribute(attributeName);
    }

    protected boolean isCurrentlyDisplayed(By locator) {
        return driver.findElements(locator).stream().anyMatch(WebElement::isDisplayed);
    }

    protected int visibleCount(By locator) {
        return driver.findElements(locator).size();
    }
}
