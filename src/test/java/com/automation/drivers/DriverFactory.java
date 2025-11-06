package com.automation.drivers;

import io.appium.java_client.windows.WindowsDriver;
import io.appium.java_client.windows.options.WindowsOptions;

import java.net.MalformedURLException;
import java.net.URI;
import java.time.Duration;

public class DriverFactory {

    private static WindowsDriver driver;

    public static WindowsDriver getDriver() {
        if (driver == null) {
            driver = createDriver();
        }
        return driver;
    }

    public static WindowsDriver createDriver() {
        try {
            String appiumUrl = "http://192.168.1.16:4723/";
            String appPath = "C:\\Users\\manue\\Documents\\project-automation-audacity\\src\\test\\resources\\Audacity\\Audacity.exe";
            String workingDir = "C:\\Users\\manue\\Documents\\project-automation-audacity\\src\\test\\resources\\Audacity";
            int commandTimeOut = 120;
            int implicityWait = 15;
            boolean maximize = true;

            WindowsOptions options = new WindowsOptions();
            options.setApp(appPath);
            options.setAppWorkingDir(workingDir);
            options.setNewCommandTimeout(Duration.ofSeconds(commandTimeOut));

            driver = new WindowsDriver(URI.create(appiumUrl).toURL(), options);
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(implicityWait));

            driver.manage().window().maximize();

        } catch (MalformedURLException e) {
            System.out.println("Error" + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Failed to start with Appium:" + e.getMessage());
        }
        return driver;
    }

    public static void quitDriver() {
        if (driver != null) {
            try {
                driver.quit();
            } catch (Exception e) {
                System.out.println("Driver closed successfully");
            } finally {
                driver = null;
            }


        }
    }

}
