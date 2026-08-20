package com.parabank.automation.tests;

import com.parabank.automation.config.ConfigReader;
import com.parabank.automation.driver.DriverFactory;
import com.parabank.automation.driver.DriverManager;
import com.parabank.automation.ui.pages.LoginPage;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public abstract class BaseTest {

    protected record RegisteredCustomer(String firstName, String lastName, String username, String password) {
    }

    protected RegisteredCustomer registerUniqueCustomer() {
        String username = "auto" + System.currentTimeMillis();
        String password = "Passw0rd!";
        String firstName = "Avery";
        String lastName = "Harlan";
        new LoginPage().openRegisterPage().register(
                firstName,
                lastName,
                "1420 Maple Ridge Ave",
                "Springfield",
                "IL",
                "62704",
                "2175550142",
                "001-01-0001",
                username,
                password);
        return new RegisteredCustomer(firstName, lastName, username, password);
    }

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        WebDriver driver = DriverFactory.createDriver();
        DriverManager.setDriver(driver);
        driver.get(ConfigReader.get("baseUrl"));
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverManager.quitDriver();
    }
}
