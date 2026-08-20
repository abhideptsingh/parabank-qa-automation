package com.parabank.automation.waits;

import com.parabank.automation.config.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class WaitUtils {

    private final WebDriverWait wait;

    public WaitUtils(WebDriver driver) {
        int timeoutSeconds = ConfigReader.getInt("explicitWaitSeconds");
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
    }

    public WebElement visible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public WebElement clickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    public boolean urlContains(String fraction) {
        return wait.until(ExpectedConditions.urlContains(fraction));
    }

    public void numberOfElementsMoreThan(By locator, int count) {
        wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(locator, count));
    }

    public String nonEmptyText(By locator) {
        return wait.until(driver -> {
            List<WebElement> elements = driver.findElements(locator);
            if (elements.isEmpty()) {
                return null;
            }
            String text = elements.get(0).getText();
            return (text == null || text.isBlank()) ? null : text.trim();
        });
    }

    public void visibleEither(By first, By second) {
        wait.until(driver -> {
            List<WebElement> firstElements = driver.findElements(first);
            List<WebElement> secondElements = driver.findElements(second);
            boolean firstVisible = !firstElements.isEmpty() && firstElements.get(0).isDisplayed();
            boolean secondVisible = !secondElements.isEmpty() && secondElements.get(0).isDisplayed();
            return firstVisible || secondVisible;
        });
    }
}
