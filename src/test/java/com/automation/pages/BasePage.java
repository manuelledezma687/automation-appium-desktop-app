package com.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static com.automation.drivers.DriverFactory.getDriver;

public class BasePage {

    protected WebDriver driver;

    public BasePage() {
        this.driver = getDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    protected void click(By locator) {
        // TO DO

    }

    protected void type(By locator, String text) {
        // TO DO
    }

    protected boolean isEnabled(By locator) {
        return true;
    }
}
