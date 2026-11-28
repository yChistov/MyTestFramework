package com.mystore.tests;

import com.codeborne.selenide.logevents.SelenideLogger;
import com.mystore.helpers.TestConfig;
import io.qameta.allure.selenide.AllureSelenide;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;

import static com.mystore.helpers.Driver.clearBrowserState;
import static com.mystore.helpers.Driver.close;
import static com.mystore.helpers.Driver.initDriver;
import static com.mystore.helpers.Driver.isDriverStarted;

public abstract class BaseTest {

    protected final TestConfig config = TestConfig.get();

    @BeforeClass
    public void setUp() {
        initDriver();
        // Same listener name = registered once, re-adding just replaces it
        SelenideLogger.addListener(
                "AllureSelenide", new AllureSelenide().screenshots(true).savePageSource(false));
    }

    @AfterMethod(alwaysRun = true)
    public void cleanUpAfterTest() {
        if (isDriverStarted()) {
            clearBrowserState();
        }
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() {
        close();
    }
}
