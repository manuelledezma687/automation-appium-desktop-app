package com.automation.steps;

import com.automation.drivers.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;

import static java.lang.Thread.sleep;

public class Hooks {

    @Before
    public void setUp() throws InterruptedException {
        DriverFactory.getDriver();
        sleep(2000);
    }

    @After
    public void tearDown() {
        DriverFactory.quitDriver();
    }
}
