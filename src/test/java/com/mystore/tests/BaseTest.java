package com.mystore.tests;

import com.codeborne.selenide.logevents.SelenideLogger;
import com.mystore.helpers.TestConfig;
import io.qameta.allure.selenide.AllureSelenide;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.asserts.SoftAssert;

import static com.mystore.helpers.Driver.clearAllCookies;
import static com.mystore.helpers.Driver.close;
import static com.mystore.helpers.Driver.initDriver;
import static com.mystore.helpers.Driver.isDriverStarted;

public abstract class BaseTest {

    protected final TestConfig config = TestConfig.get();
    protected final Logger logger = LoggerFactory.getLogger(getClass());
    protected SoftAssert softAssert;

    @BeforeClass
    public void setUp() {
        initDriver();
        SelenideLogger.addListener(
                "AllureSelenide", new AllureSelenide().screenshots(true).savePageSource(false));
    }

    @BeforeMethod
    public void initSoftAssert() {
        softAssert = new SoftAssert();
    }

    @AfterMethod(alwaysRun = true)
    public void cleanUpAfterTest() {
        if (isDriverStarted()) {
            clearAllCookies();
        }
        // assertAll() last, so cleanup runs even when soft assertions failed
        softAssert.assertAll();
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() {
        close();
    }
}
